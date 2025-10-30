package com.example.fragement

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class FragmentExample : Fragment() {

    private var listener: OnFragmentInteractionListener? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_example, container, false)
        val textView: TextView = view.findViewById(R.id.textView)
        val button: Button = view.findViewById(R.id.button)

        val message = arguments?.getString("message_key")
        textView.text = message

        button.setOnClickListener {
            listener?.onFragmentInteraction("Message from Fragment")
        }

        return view
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is OnFragmentInteractionListener) {
            listener = context
        } else {
            throw RuntimeException("$context must implement OnFragmentInteractionListener")
        }
    }

    override fun onDetach() {
        super.onDetach()
        listener = null
    }

    interface OnFragmentInteractionListener {
        fun onFragmentInteraction(message: String)
    }

    companion object {
        fun newInstance(message: String): FragmentExample {
            val fragment = FragmentExample()
            val args = Bundle()
            args.putString("message_key", message)
            fragment.arguments = args
            return fragment
        }
    }
}