package com.yourorg.smartclass.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.content.Intent
import androidx.recyclerview.widget.RecyclerView
import com.yourorg.smartclass.R
import com.yourorg.smartclass.data.Course

class CourseAdapter(
    private var courses: List<Course>
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    class CourseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvCourseTitle)
        val tvDesc: TextView = itemView.findViewById(R.id.tvCourseDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_course, parent, false)
        return CourseViewHolder(view)
    }

   override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
    val course = courses[position]
    holder.tvTitle.text = course.title
    holder.tvDesc.text = course.description

    holder.itemView.setOnClickListener {
        val intent = Intent(holder.itemView.context, CourseDetailActivity::class.java)
        intent.putExtra("COURSE_ID", course.id)
        holder.itemView.context.startActivity(intent)
    }
}


    override fun getItemCount(): Int = courses.size

    fun updateData(newCourses: List<Course>) {
        courses = newCourses
        notifyDataSetChanged()
    }
}
