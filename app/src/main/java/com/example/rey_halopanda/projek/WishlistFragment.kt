package com.example.rey_halopanda.projek

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rey_halopanda.R

class WishlistFragment : Fragment() {

    private lateinit var rvWishlist: RecyclerView
    private lateinit var layoutEmpty: LinearLayout
    private lateinit var tvJumlahFavorit: TextView
    private lateinit var adapter: WishlistAdapter
    private var wishlistItems = mutableListOf<WishlistItem>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_wishlist, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnBack = view.findViewById<ImageButton>(R.id.btnBackWishlist)
        rvWishlist = view.findViewById(R.id.rvWishlist)
        layoutEmpty = view.findViewById(R.id.layoutEmptyWishlist)
        tvJumlahFavorit = view.findViewById(R.id.tvJumlahFavorit)

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        wishlistItems = WishlistManager.getWishlist(requireContext())

        adapter = WishlistAdapter(
            items = wishlistItems,
            onDeleteClick = { item, position ->
                WishlistManager.removeItem(requireContext(), item.id)
                wishlistItems.removeAt(position)
                adapter.notifyItemRemoved(position)
                updateUIState()
                Toast.makeText(requireContext(), "${item.nama} dihapus dari favorit", Toast.LENGTH_SHORT).show()
            },
            onOrderClick = { item ->
                Toast.makeText(requireContext(), "Menambahkan ${item.nama} ke pesanan...", Toast.LENGTH_SHORT).show()
            }
        )

        rvWishlist.layoutManager = LinearLayoutManager(requireContext())
        rvWishlist.adapter = adapter

        updateUIState()
    }

    private fun updateUIState() {
        tvJumlahFavorit.text = "${wishlistItems.size} Item"
        if (wishlistItems.isEmpty()) {
            rvWishlist.visibility = View.GONE
            layoutEmpty.visibility = View.VISIBLE
        } else {
            rvWishlist.visibility = View.VISIBLE
            layoutEmpty.visibility = View.GONE
        }
    }
}