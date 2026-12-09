
package com.icall.phone

import android.telecom.Call
import android.telecom.InCallService

class PhoneCallService : InCallService() {

    override fun onCallAdded(call: Call) {
        super.onCallAdded(call)

        call.registerCallback(object : Call.Callback() {

            override fun onStateChanged(
                call: Call,
                state: Int
            ) {
                super.onStateChanged(call, state)
            }

        })
    }

    override fun onCallRemoved(call: Call) {
        super.onCallRemoved(call)
    }
}
