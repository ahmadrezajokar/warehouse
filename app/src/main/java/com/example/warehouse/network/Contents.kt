package com.example.warehouse.network



class Contents {
    companion object {
            const val BASE_URL = "http://81.91.151.164:8095/"
            const val GET_BIKES = "wareHouse/bikes/get"
            const val GET_BODY = "wareHouse/body/get"
            const val GET_USER_CodeMile = "wareHouse/user/get/{codeMili}"
            const val GET_USER = "wareHouse/user/get"
            const val POST_BODY = "wareHouse/body/create"
            const val POST_BATH_BODY  = "wareHouse/body/batchCreate"
            const val POST_BATCHBODY = "wareHouse/body/batchCreate"
            const val POST_BACKWHEEL = "wareHouse/backWheel/create"
            const val POST_BACKWHEEL_U = "wareHouse/backWheel/update/"
            const val POST_BACKWHEEL_D = "wareHouse/backWheel/delete/"
            const val POST_FRONTWHEEL = "wareHouse/frontWheel/create"
            const val POST_FRONTWHEEL_U = "wareHouse/frontWheel/update/"
            const val POST_FRONTWHEEL_D = "wareHouse/frontWheel/delete/"
            const val POST_LOCK = "wareHouse/lock/create"
            const val POST_LOCK_U = "wareHouse/lock/update/"
            const val POST_LOCK_D = "wareHouse/lock/delete/"
            const val POST_SADDLE = "wareHouse/saddle/create"
            const val POST_SADDLE_U = "wareHouse/saddle/update/"
            const val POST_SADDLE_D = "wareHouse/saddle/delete/"
            const val POST_STIRRUP = "wareHouse/stirrup/create"
            const val POST_STIRRUP_U = "wareHouse/stirrup/update/"
            const val POST_STIRRUP_D = "wareHouse/stirrup/delete/"
            const val POST_COMMAND = "wareHouse/command/create"
            const val POST_COMMAND_U = "wareHouse/command/update/"
            const val POST_COMMAND_D = "wareHouse/command/delete/"
            const val POST_BIKES = "wareHouse/bikes/create"
            const val POST_BIKES_U = "wareHouse/bikes/update/"
            const val POST_BIKES_D = "wareHouse/bikes/delete/"
            const val POST_USER = "wareHouse/user/create"
            const val POST_USER_U = "wareHouse/user/update/{codeMli}"
            const val POST_USER_D = "wareHouse/user/delete/"
            const val API_KEY = "Authorization: 406d1625-30d9-424a-8d95-44e268fb7789"
        }

}