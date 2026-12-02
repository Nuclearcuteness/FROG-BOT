package p306j0;

import android.view.ViewStructure;

/* renamed from: j0.c */
/* loaded from: classes3.dex */
public final class C8885c {

    /* renamed from: a */
    public static final C8885c f37180a = new C8885c();

    /* renamed from: a */
    public final int m14746a(ViewStructure viewStructure, int i8) {
        int addChildCount;
        addChildCount = viewStructure.addChildCount(i8);
        return addChildCount;
    }

    /* renamed from: b */
    public final ViewStructure m14747b(ViewStructure viewStructure, int i8) {
        ViewStructure newChild;
        newChild = viewStructure.newChild(i8);
        return newChild;
    }

    /* renamed from: c */
    public final void m14748c(ViewStructure viewStructure, int i8, int i9, int i10, int i11, int i12, int i13) {
        viewStructure.setDimens(i8, i9, i10, i11, i12, i13);
    }

    /* renamed from: d */
    public final void m14749d(ViewStructure viewStructure, int i8, String str, String str2, String str3) {
        viewStructure.setId(i8, str, str2, str3);
    }
}
