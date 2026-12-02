package p070I0;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p008B.AbstractC0203L;

/* renamed from: I0.k0 */
/* loaded from: classes.dex */
public final class C1616k0 {

    /* renamed from: a */
    public final Context f5657a;

    public C1616k0(Context context) {
        this.f5657a = context;
    }

    /* renamed from: a */
    public final void m3549a(String str) {
        try {
            this.f5657a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e3) {
            throw new IllegalArgumentException(AbstractC0203L.m508i('.', "Can't open ", str), e3);
        }
    }
}
