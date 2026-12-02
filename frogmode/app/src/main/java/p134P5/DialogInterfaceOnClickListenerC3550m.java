package p134P5;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;

/* renamed from: P5.m */
/* loaded from: classes3.dex */
public final class DialogInterfaceOnClickListenerC3550m implements DialogInterface.OnClickListener {

    /* renamed from: m */
    public final /* synthetic */ int f12893m;

    /* renamed from: n */
    public final /* synthetic */ Intent f12894n;

    /* renamed from: o */
    public final /* synthetic */ Object f12895o;

    public /* synthetic */ DialogInterfaceOnClickListenerC3550m(Intent intent, Object obj, int i8) {
        this.f12893m = i8;
        this.f12894n = intent;
        this.f12895o = obj;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [N5.g, java.lang.Object] */
    /* renamed from: a */
    public final void m6534a() {
        switch (this.f12893m) {
            case 0:
                Intent intent = this.f12894n;
                if (intent != null) {
                    ((GoogleApiActivity) this.f12895o).startActivityForResult(intent, 2);
                    break;
                }
                break;
            default:
                Intent intent2 = this.f12894n;
                if (intent2 != null) {
                    this.f12895o.m5575a(intent2, 2);
                    break;
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i8) {
        try {
            try {
                m6534a();
            } catch (ActivityNotFoundException e3) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e3);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
