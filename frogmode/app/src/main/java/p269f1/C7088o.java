package p269f1;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import p001A0.C0023e;
import p062H0.InterfaceC1395m0;
import p070I0.AbstractC1585a;
import p186V6.InterfaceC5042c;
import p188W.C5151o;
import p247c4.C6491A;
import p268f0.InterfaceC7068j;
import p268f0.InterfaceC7069k;

/* renamed from: f1.o */
/* loaded from: classes3.dex */
public final class C7088o extends AbstractC7080g {

    /* renamed from: I */
    public final View f28496I;

    /* renamed from: J */
    public final C0023e f28497J;

    /* renamed from: K */
    public InterfaceC7068j f28498K;

    /* renamed from: L */
    public InterfaceC5042c f28499L;

    /* renamed from: M */
    public InterfaceC5042c f28500M;

    /* renamed from: N */
    public InterfaceC5042c f28501N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7088o(Context context, InterfaceC5042c interfaceC5042c, C5151o c5151o, InterfaceC7069k interfaceC7069k, int i8, InterfaceC1395m0 interfaceC1395m0) {
        super(context, c5151o, i8, r4, r5, interfaceC1395m0);
        View view = (View) interfaceC5042c.mo350c(context);
        C0023e c0023e = new C0023e();
        this.f28496I = view;
        this.f28497J = c0023e;
        setClipChildren(false);
        String valueOf = String.valueOf(i8);
        Object mo1556d = interfaceC7069k != null ? interfaceC7069k.mo1556d(valueOf) : null;
        SparseArray<Parcelable> sparseArray = mo1556d instanceof SparseArray ? (SparseArray) mo1556d : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (interfaceC7069k != null) {
            setSavableRegistryEntry(interfaceC7069k.mo1555c(valueOf, new C7087n(this, 0)));
        }
        C7074a c7074a = C7074a.f28438r;
        this.f28499L = c7074a;
        this.f28500M = c7074a;
        this.f28501N = c7074a;
    }

    /* renamed from: l */
    public static final void m12410l(C7088o c7088o) {
        c7088o.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(InterfaceC7068j interfaceC7068j) {
        InterfaceC7068j interfaceC7068j2 = this.f28498K;
        if (interfaceC7068j2 != null) {
            ((C6491A) interfaceC7068j2).m11290a0();
        }
        this.f28498K = interfaceC7068j;
    }

    public final C0023e getDispatcher() {
        return this.f28497J;
    }

    public final InterfaceC5042c getReleaseBlock() {
        return this.f28501N;
    }

    public final InterfaceC5042c getResetBlock() {
        return this.f28500M;
    }

    public /* bridge */ /* synthetic */ AbstractC1585a getSubCompositionView() {
        return null;
    }

    public final InterfaceC5042c getUpdateBlock() {
        return this.f28499L;
    }

    public final void setReleaseBlock(InterfaceC5042c interfaceC5042c) {
        this.f28501N = interfaceC5042c;
        setRelease(new C7087n(this, 1));
    }

    public final void setResetBlock(InterfaceC5042c interfaceC5042c) {
        this.f28500M = interfaceC5042c;
        setReset(new C7087n(this, 2));
    }

    public final void setUpdateBlock(InterfaceC5042c interfaceC5042c) {
        this.f28499L = interfaceC5042c;
        setUpdate(new C7087n(this, 3));
    }

    public View getViewRoot() {
        return this;
    }
}
