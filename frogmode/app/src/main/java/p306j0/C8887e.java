package p306j0;

import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager$AutofillCallback;

/* renamed from: j0.e */
/* loaded from: classes.dex */
public final class C8887e extends AutofillManager$AutofillCallback {

    /* renamed from: a */
    public static final C8887e f37182a = new C8887e();

    /* renamed from: a */
    public final void m14759a(C8883a c8883a) {
        c8883a.f37179c.registerCallback(this);
    }

    /* renamed from: b */
    public final void m14760b(C8883a c8883a) {
        c8883a.f37179c.unregisterCallback(this);
    }

    public final void onAutofillEvent(View view, int i8, int i9) {
        super.onAutofillEvent(view, i8, i9);
        Log.d("Autofill Status", i9 != 1 ? i9 != 2 ? i9 != 3 ? "Unknown status event." : "Autofill popup isn't shown because autofill is not available.\n\nDid you set up autofill?\n1. Go to Settings > System > Languages&input > Advanced > Autofill Service\n2. Pick a service\n\nDid you add an account?\n1. Go to Settings > System > Languages&input > Advanced\n2. Click on the settings icon next to the Autofill Service\n3. Add your account" : "Autofill popup was hidden." : "Autofill popup was shown.");
    }
}
