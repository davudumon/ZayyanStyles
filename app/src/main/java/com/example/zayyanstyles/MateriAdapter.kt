import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.zayyanstyles.databinding.ItemMateriBinding

data class Materi(
    val judul: String,
    val deskripsi: String,
    val tanggal: String
)

class MateriAdapter(
    private val listMateri: List<Materi>,
    private val onItemClick: (Materi) -> Unit
) : RecyclerView.Adapter<MateriAdapter.MateriViewHolder>() {

    inner class MateriViewHolder(val binding: ItemMateriBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(materi: Materi) {
            with(binding) {
                textViewJudul.text = materi.judul
                textViewDeskripsi.text = materi.deskripsi
                textViewTanggal.text = materi.tanggal

                root.setOnClickListener {
                    onItemClick(materi)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MateriViewHolder {
        val binding = ItemMateriBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MateriViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MateriViewHolder, position: Int) {
        holder.bind(listMateri[position])
    }

    override fun getItemCount(): Int = listMateri.size
}


