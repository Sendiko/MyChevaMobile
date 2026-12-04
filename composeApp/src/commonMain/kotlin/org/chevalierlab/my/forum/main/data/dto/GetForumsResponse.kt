package org.chevalierlab.my.forum.main.data.dto

import org.chevalierlab.my.core.network.dto.PaginatorDto
import org.chevalierlab.my.forum.core.data.dto.ForumItems

typealias GetForumsResponse = PaginatorDto<ForumItems>
