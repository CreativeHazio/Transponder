package com.upwork.transponder.core.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import transponder.composeapp.generated.resources.Res
import transponder.composeapp.generated.resources.hide
import transponder.composeapp.generated.resources.show

@Composable
fun LabelAndTextfield(
    modifier: Modifier = Modifier,
    label: String,
    placeholder: String? = null,
    isPasswordField: Boolean = false,
    colors: TextFieldColors = TextFieldDefaults.colors(),
    shape: Shape = RoundedCornerShape(8.dp),
    value: String,
    onValueChange: (String) -> Unit
) {

    var showPassword by remember {
        mutableStateOf(false)
    }

    Column {
        Text(
            modifier = Modifier.fillMaxWidth()
                .padding(start = 8.dp),
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Start,
        )
        Spacer(modifier = Modifier.size(8.dp))
        TextField(
            modifier = modifier,
            colors = colors,
            shape = shape,
            textStyle = MaterialTheme.typography.bodyMedium,
            value = value,
            onValueChange = {
                onValueChange(it)
            },
            placeholder = {
                if (placeholder != null) {
                    Text(
                        placeholder,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            },
            visualTransformation = when {
                !isPasswordField -> VisualTransformation.None
                showPassword -> VisualTransformation.None
                else -> PasswordVisualTransformation()
            },
            trailingIcon = {
                if (isPasswordField){
                    IconButton(
                        onClick = {
                            showPassword = !showPassword
                        }
                    ){
                        Icon(
                            painter = if (showPassword) painterResource(Res.drawable.show) else
                                painterResource(Res.drawable.hide),
                            contentDescription = if (showPassword) "Show Password" else
                                "Hide Password"
                        )
                    }
                }
            }
        )
    }

}