package p269f1;

import android.os.Parcelable;
import android.util.SparseArray;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: f1.n */
/* loaded from: classes3.dex */
public final class C7087n extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f28494n;

    /* renamed from: o */
    public final /* synthetic */ C7088o f28495o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7087n(C7088o c7088o, int i8) {
        super(0);
        this.f28494n = i8;
        this.f28495o = c7088o;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f28494n) {
            case 0:
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                this.f28495o.f28496I.saveHierarchyState(sparseArray);
                break;
            case 1:
                C7088o c7088o = this.f28495o;
                c7088o.getReleaseBlock().mo350c(c7088o.f28496I);
                C7088o.m12410l(c7088o);
                break;
            case 2:
                C7088o c7088o2 = this.f28495o;
                c7088o2.getResetBlock().mo350c(c7088o2.f28496I);
                break;
            default:
                C7088o c7088o3 = this.f28495o;
                c7088o3.getUpdateBlock().mo350c(c7088o3.f28496I);
                break;
        }
        return C0900B.f3255a;
    }
}
