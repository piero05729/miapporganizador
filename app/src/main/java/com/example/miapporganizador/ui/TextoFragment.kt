package com.tuapp.tunombre.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.example.miapporganizador.R


class TextoFragment : Fragment() {

    companion object {
        private const val ARG_TEXTO = "arg_texto"

        fun newInstance(texto: String): TextoFragment {
            val fragment = TextoFragment()
            val args = Bundle()
            args.putString(ARG_TEXTO, texto)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_texto, container, false)
        val textView: TextView = view.findViewById(R.id.textViewTexto)
        textView.text = arguments?.getString(ARG_TEXTO) ?: "Sin texto"
        return view
    }
}
