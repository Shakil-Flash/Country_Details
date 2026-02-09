package com.example.country_details

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.country_details.databinding.ListsBinding

class CountryAdapter(
    private val countries: List<Country>
): RecyclerView.Adapter<CountryAdapter.CountriViewHolder>() {
    inner class CountriViewHolder(val binding: ListsBinding):
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CountriViewHolder {
        val binding = ListsBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return CountriViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: CountriViewHolder,
        position: Int
    ) {
        val country = countries[position]
        holder.binding.countryName.text = country.name
        holder.binding.countryCapital.text = country.capital
        holder.binding.countryDescription.text = country.description
        holder.binding.countryImage.setImageResource(country.image)
    }

    override fun getItemCount(): Int = countries.size

}