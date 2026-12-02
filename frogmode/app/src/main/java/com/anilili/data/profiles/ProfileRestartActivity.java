package com.anilili.data.profiles;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import com.anilili.MainActivity;

/* loaded from: classes3.dex */
public final class ProfileRestartActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("com.anilili.extra.PROFILE_RESTART_PID", -1);
        if (intExtra > 0 && intExtra != Process.myPid()) {
            Process.killProcess(intExtra);
        }
        startActivity(new Intent(this, (Class<?>) MainActivity.class).addFlags(268468224).putExtra("com.anilili.extra.PROFILE_SWITCHED", true));
        finish();
        Runtime.getRuntime().exit(0);
    }
}
