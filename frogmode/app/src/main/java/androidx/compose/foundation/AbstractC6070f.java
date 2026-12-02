package androidx.compose.foundation;

import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.focus.FocusTargetNode$FocusTargetElement;
import com.google.android.gms.internal.cast.AbstractC6577C;
import p000A.C0013n;
import p062H0.AbstractC1368Y;
import p070I0.C1552J0;
import p295i0.AbstractC7737p;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p415w.C11640J;
import p415w.C11643M;

/* renamed from: androidx.compose.foundation.f */
/* loaded from: classes.dex */
public abstract class AbstractC6070f {

    /* renamed from: a */
    public static final C1552J0 f24351a = new C1552J0();

    static {
        new AbstractC1368Y() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            public final int hashCode() {
                return AbstractC6577C.m11692E(this);
            }

            @Override // p062H0.AbstractC1368Y
            /* renamed from: i */
            public final AbstractC7737p mo2971i() {
                return new C11640J();
            }

            @Override // p062H0.AbstractC1368Y
            /* renamed from: o */
            public final /* bridge */ /* synthetic */ void mo2972o(AbstractC7737p abstractC7737p) {
            }
        };
    }

    /* renamed from: a */
    public static final InterfaceC7738q m10182a(InterfaceC7738q interfaceC7738q) {
        return AbstractC6093a.m10256a(interfaceC7738q.mo483j(f24351a), C11643M.f49339o).mo483j(FocusTargetNode$FocusTargetElement.f24512m);
    }

    /* renamed from: b */
    public static final InterfaceC7738q m10183b(InterfaceC7738q interfaceC7738q, boolean z8, C0013n c0013n) {
        return interfaceC7738q.mo483j(z8 ? new FocusableElement(c0013n) : C7735n.f31624m);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC7738q m10184c(InterfaceC7738q interfaceC7738q, boolean z8, int i8) {
        if ((i8 & 1) != 0) {
            z8 = true;
        }
        return m10183b(interfaceC7738q, z8, null);
    }
}
