package com.yourorg.smartclass.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.yourorg.smartclass.R
import com.yourorg.smartclass.data.Course

class CourseListAdapter(
    private var courses: List<Course>,
    private val onClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseListAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tvCourseTitle)
        val desc: TextView = itemView.findViewById(R.id.tvCourseDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_course, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = courses.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val course = courses[position]
        holder.title.text = course.title
        holder.desc.text = course.description
        holder.itemView.setOnClickListener { onClick(course) }
    }

    fun updateData(newCourses: List<Course>) {
        courses = newCourses
        notifyDataSetChanged()
    }
}