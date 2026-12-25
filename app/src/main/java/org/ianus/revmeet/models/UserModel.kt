package org.ianus.revmeet.models

data class UserModel(var id: Long = 0,
                     var username: String = "",
                     var email: String = "",
                     var displayName: String = "",
                     var bio : String = "")


