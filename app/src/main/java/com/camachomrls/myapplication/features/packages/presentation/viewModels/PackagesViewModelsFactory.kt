import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.camachomrls.myapplication.features.packages.domain.usecases.CreatePackageUseCase
import com.camachomrls.myapplication.features.packages.domain.usecases.GetPackageByIdUseCase
import com.camachomrls.myapplication.features.packages.domain.usecases.UpdatePackageUseCase
import com.camachomrls.myapplication.features.packages.domain.usescases.DeletePackageUseCase
import com.camachomrls.myapplication.features.packages.domain.usescases.GetPackagesUseCase
import com.camachomrls.myapplication.features.packages.presentation.viewModels.PackagesViewModel

class PackagesViewModelsFactory(
    private val getPackagesUseCase: GetPackagesUseCase,
    private val getPackageByIdUseCase: GetPackageByIdUseCase,
    private val createPackageUseCase: CreatePackageUseCase,
    private val updatePackageUseCase: UpdatePackageUseCase,
    private val deletePackageUseCase: DeletePackageUseCase
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PackagesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PackagesViewModel(
                getPackagesUseCase,
                getPackageByIdUseCase,
                createPackageUseCase,
                updatePackageUseCase,
                deletePackageUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}