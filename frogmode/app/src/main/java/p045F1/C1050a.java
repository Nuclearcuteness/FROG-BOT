package p045F1;

import android.text.Editable;
import p028D1.C0521A;

/* renamed from: F1.a */
/* loaded from: classes3.dex */
public final class C1050a extends Editable.Factory {

    /* renamed from: a */
    public static final Object f3719a = new Object();

    /* renamed from: b */
    public static volatile C1050a f3720b;

    /* renamed from: c */
    public static Class f3721c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f3721c;
        return cls != null ? new C0521A(cls, charSequence) : super.newEditable(charSequence);
    }
}
