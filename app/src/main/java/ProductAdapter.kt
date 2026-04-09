import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.assesment1_job1.databinding.ProductItemBinding

class ProductAdapter(private val list:List<Product>): RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(val binding: ProductItemBinding) : RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int): ProductAdapter.ProductViewHolder {
        val binding = ProductItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProductViewHolder(binding)

    }

    override fun onBindViewHolder(holder: ProductAdapter.ProductViewHolder, position: Int) {

        val product = list[position]

        holder.binding.ProductName.text = product.title
        holder.binding.ProductDescription.text = product.description
        holder.binding.ProductPrice.text = "$" + product.price


        Glide.with(holder.itemView.context)
            .load(product.image)
            .into(holder.binding.ProductImage)


    }

    override fun getItemCount(): Int {
        return list.size


    }


}