import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.camachomrls.myapplication.features.jsonplaceholder.domain.entities.Posts
import com.camachomrls.myapplication.features.jsonplaceholder.domain.usecases.GetPostsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PostsViewModel(
    private val getPostsUseCase: GetPostsUseCase
) : ViewModel() {

    // 1. Declara la variable de estado aquí
    private val _posts = MutableStateFlow<List<Posts>>(emptyList())
    val posts = _posts.asStateFlow()

    init {
        loadPosts()
    }

    private fun loadPosts() {
        viewModelScope.launch {
            val result = getPostsUseCase()
            result.onSuccess { lista ->
                _posts.value = lista
            }
        }
    }
}