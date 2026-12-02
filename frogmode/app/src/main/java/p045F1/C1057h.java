package p045F1;

import android.widget.EditText;
import java.lang.ref.WeakReference;
import p028D1.AbstractC0536h;

/* renamed from: F1.h */
/* loaded from: classes3.dex */
public final class C1057h extends AbstractC0536h {

    /* renamed from: a */
    public final WeakReference f3734a;

    public C1057h(EditText editText) {
        this.f3734a = new WeakReference(editText);
    }

    @Override // p028D1.AbstractC0536h
    /* renamed from: b */
    public final void mo1333b() {
        C1058i.m2140a((EditText) this.f3734a.get(), 1);
    }
}
