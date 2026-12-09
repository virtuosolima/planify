package br.edu.ifpe.planify

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.core.content.ContextCompat
import androidx.credentials.CredentialManager
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialException
import androidx.lifecycle.viewmodel.compose.viewModel
import br.edu.ifpe.planify.navigation.NavGraph
import br.edu.ifpe.planify.ui.theme.PlanifyTheme
import br.edu.ifpe.planify.ui.viewmodel.SettingsViewModel
import br.edu.ifpe.planify.ui.viewmodel.SettingsViewModelFactory
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val TAG = "MainActivityAuth"

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (!isGranted) {
            Toast.makeText(this, "Notificações desativadas. Você não receberá lembretes.", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        askNotificationPermission()

        setContent {
            val application = application as PlanifyApplication
            val settingsViewModel: SettingsViewModel = viewModel(
                factory = SettingsViewModelFactory(application.preferencesManager)
            )
            val themePreference by settingsViewModel.themePreference.collectAsState()
            val coroutineScope = rememberCoroutineScope()

            PlanifyTheme(themePreference = themePreference) {
                NavGraph(
                    onGoogleSignIn = { 
                        coroutineScope.launch {
                            performGoogleSignIn()
                        }
                    }
                )
            }
        }
    }

    private suspend fun performGoogleSignIn() {
        val credentialManager = CredentialManager.create(this)
        
        val googleIdOption: GetGoogleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(false)
            .setServerClientId(getString(R.string.default_web_client_id))
            .build()

        val request: GetCredentialRequest = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        try {
            val result = credentialManager.getCredential(
                context = this,
                request = request
            )
            handleSignIn(result)
        } catch (e: GetCredentialException) {
            Log.e(TAG, "Erro ao autenticar: ${e.message}")
            Toast.makeText(this, "Erro ao autenticar: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun handleSignIn(result: GetCredentialResponse) {
        val credential = result.credential
        
        try {
            when {
                credential is GoogleIdTokenCredential -> {
                    firebaseAuthWithGoogle(credential.idToken)
                }
                credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL -> {
                    val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                    firebaseAuthWithGoogle(googleIdTokenCredential.idToken)
                }
                else -> {
                    Log.e(TAG, "Tipo inesperado: ${credential.type}")
                    Toast.makeText(this, "Tipo de credencial não reconhecido: ${credential.type}", Toast.LENGTH_LONG).show()
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Erro ao processar credencial: ${e.message}")
            Toast.makeText(this, "Erro ao processar login: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun firebaseAuthWithGoogle(idToken: String) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        FirebaseAuth.getInstance().signInWithCredential(credential)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Toast.makeText(this, "Bem-vindo ao Planify!", Toast.LENGTH_SHORT).show()
                } else {
                    Log.e(TAG, "Firebase Auth falhou", task.exception)
                    Toast.makeText(this, "Falha na autenticação com Firebase.", Toast.LENGTH_SHORT).show()
                }
            }
    }

    private fun askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) !=
                PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }
}
