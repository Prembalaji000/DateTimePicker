//package com.example.datetimepickercompose
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent {
//            ComposeDateTimePickerTheme {
//                var pickedDate by remember {
//                    mutableStateOf(LocalDate.now())
//                }
//                var pickedTime by remember {
//                    mutableStateOf(LocalTime.NOON)
//                }
//                val formattedDate by remember {
//                    derivedStateOf {
//                        DateTimeFormatter
//                            .ofPattern("MMM dd yyyy")
//                            .format(pickedDate)
//                    }
//                }
//                val formattedTime by remember {
//                    derivedStateOf {
//                        DateTimeFormatter
//                            .ofPattern("hh:mm")
//                            .format(pickedTime)
//                    }
//                }
//
//                val dateDialogState = rememberMaterialDialogState()
//                val timeDialogState = rememberMaterialDialogState()
//
//                Column(
//                    modifier = Modifier
//                        .fillMaxSize(),
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                    verticalArrangement = Arrangement.Center
//                ) {
//                    Button(onClick = {
//                        dateDialogState.show()
//                    }) {
//                        Text(text = "Pick date")
//                    }
//                    Text(text = formattedDate)
//                    Spacer(modifier = Modifier.height(16.dp))
//                    Button(onClick = {
//                        timeDialogState.show()
//                    }) {
//                        Text(text = "Pick time")
//                    }
//                    Text(text = formattedTime)
//                }
//                MaterialDialog(
//                    dialogState = dateDialogState,
//                    buttons = {
//                        positiveButton(text = "Ok") {
//                            Toast.makeText(
//                                applicationContext,
//                                "Clicked ok",
//                                Toast.LENGTH_LONG
//                            ).show()
//                        }
//                        negativeButton(text = "Cancel")
//                    }
//                ) {
//                    datepicker(
//                        initialDate = LocalDate.now(),
//                        title = "Pick a date",
//                        allowedDateValidator = {
//                            it.dayOfMonth % 2 == 1
//                        }
//                    ) {
//                        pickedDate = it
//                    }
//                }
//                MaterialDialog(
//                    dialogState = timeDialogState,
//                    buttons = {
//                        positiveButton(text = "Ok") {
//                            Toast.makeText(
//                                applicationContext,
//                                "Clicked ok",
//                                Toast.LENGTH_LONG
//                            ).show()
//                        }
//                        negativeButton(text = "Cancel")
//                    }
//                ) {
//                    timepicker(
//                        initialTime = LocalTime.NOON,
//                        title = "Pick a time",
//                        timeRange = LocalTime.MIDNIGHT..LocalTime.NOON
//                    ) {
//                        pickedTime = it
//                    }
//                }
//            }
//        }
//    }
//}