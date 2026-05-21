package com.example.kotlinstudy

import android.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlinstudy.ui.theme.KotlinStudyTheme

@Composable
fun PostDetailScreen(
    viewModel: PostViewModel,
    onBack: () -> Unit
) {

    val post by viewModel.selectedPost.collectAsState()
    val context = LocalContext.current

    if (post == null) {

        Text("로딩중...")

    } else {
        val currentPost = post!!
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "뒤로가기",
                modifier = Modifier.clickable{
                    onBack()
                },
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = currentPost.title,
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = post!!.body
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "작성일: ${post!!.createdAt}"
            )

            Row(modifier = Modifier.fillMaxWidth().padding(top = 24.dp)) {
                //id - 1
                // if id-1 결과가 0일경우 첫페이지 입니다 메세지 출력
                Text(
                    text = "⬅ 이전글",
                    modifier = Modifier.padding(16.dp).clickable {

                        val currentId = post!!.id.toInt()

                        if (currentId <= (currentPost.maxCount.toInt()-(currentPost.maxCount.toInt()-1))) {

                            android.widget.Toast
                                .makeText(
                                    context,
                                    "첫 페이지입니다",
                                    android.widget.Toast.LENGTH_SHORT
                                )
                                .show()

                        } else {

                            viewModel.moveToPrevPost()
                        }
                    },
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.weight(1f))
                //id + 1
                //if id+1 결과가 없을경우 마지막 페이지 입니다 메세지 출력
                Text(
                    text = "➡ 다음글",
                    modifier = Modifier.padding(16.dp).clickable{
                        val currentId = post!!.id.toInt()
                        if(currentId >= currentPost.maxCount.toInt()){
                            android.widget.Toast
                                .makeText(
                                    context,
                                    "마지막 페이지입니다",
                                    android.widget.Toast.LENGTH_SHORT
                                ).show()
                        }else{
                            viewModel.moveToNextPost()
                        }
                    },
                    style = MaterialTheme.typography.titleMedium
                )
            }

        }
    }
}