package com.example.arsitektur.view.uicontroller

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TampilSiswa(

    statusUiSiswa: Siswa,
    onBackButtonClicked: () -> Unit
) {

    val items = listOf(
        Pair(first = stringResource(id = R.string.nama_lengkap), second = statusUiSiswa.nama),
        Pair(first = stringResource(id = R.string.jenis_kelamin), second = statusUiSiswa.gender),
        Pair(first = stringResource(id = R.string.alamat), second = statusUiSiswa.alamat)
    )

    Scaffold(
        modifier = Modifier,
        topBar = {
            // edit 3 : Mengatur tampilan TopAppBar dengan judul "Data Siswa" dan warna background
            TopAppBar(
                title = { Text(text = stringResource(id = R.string.data_siswa), color = Color.White) },
                colors = TopAppBarDefaults.mediumTopAppBarColors(containerColor = colorResource(id = R.color.purple_500))
            )
        } { isiRuang ->
            Column(
                modifier = Modifier.padding(paddingValues = isiRuang),
                verticalArrangement = Arrangement.SpaceBetween
            )
            {
                Column(
                    modifier = Modifier.padding(all = dimensionResource(id = R.dimen.padding_medium)),
                    verticalArrangement = Arrangement.spacedBy(space = dimensionResource(id = R.dimen.padding_small))
                )

                {

                    items.forEach { item ->
                        Column {
                            Text(text = item.first.uppercase(), fontSize = 16.sp)
                            // Menampilkan Isi Data (Value)
                            Text(text = item.second, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        }
                        // Menambahkan garis pembatas antar item
                        Divider(thickness = dimensionResource(id = R.dimen.thickness_divider))
                    }
                    Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.spacer_medium)))


                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = onBackButtonClicked
                    ) {
                        Text(text = stringResource(id = R.string.back))
                    }
                }
            }
        }
                }