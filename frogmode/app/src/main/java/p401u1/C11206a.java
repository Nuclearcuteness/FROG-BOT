package p401u1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: u1.a */
/* loaded from: classes3.dex */
public final class C11206a extends ClickableSpan {

    /* renamed from: a */
    public final int f47652a;

    /* renamed from: b */
    public final C11212g f47653b;

    /* renamed from: c */
    public final int f47654c;

    public C11206a(int i8, C11212g c11212g, int i9) {
        this.f47652a = i8;
        this.f47653b = c11212g;
        this.f47654c = i9;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f47652a);
        this.f47653b.f47666a.performAction(this.f47654c, bundle);
    }
}
