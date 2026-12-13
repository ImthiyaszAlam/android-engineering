package com.imthiyas.notesapp.navigation



import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.imthiyas.notesapp.presentation.editor.NoteEditorScreen
import com.imthiyas.notesapp.presentation.notes.NotesScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "notes"
    ) {

        composable("notes") {
            NotesScreen(
                onAddNote = {
                    navController.navigate("editor")
                },
                onEditNote = { id ->
                    navController.navigate("editor/$id")
                }
            )
        }

        // Create note
        composable("editor") {
            NoteEditorScreen(
                noteId = null,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // Edit note
        composable(
            route = "editor/{noteId}",
            arguments = listOf(
                navArgument("noteId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val noteId = backStackEntry.arguments
                ?.getInt("noteId")

            NoteEditorScreen(
                noteId = noteId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
