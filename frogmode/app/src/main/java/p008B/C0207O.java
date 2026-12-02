package p008B;

import p186V6.InterfaceC5045f;
import p195W6.AbstractC5445l;

/* renamed from: B.O */
/* loaded from: classes3.dex */
public final class C0207O extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ int f720n;

    /* renamed from: o */
    public final /* synthetic */ int[] f721o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0207O(int[] iArr, int i8) {
        super(3);
        this.f720n = i8;
        this.f721o = iArr;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f720n) {
            case 0:
                int intValue = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                return Integer.valueOf(this.f721o[intValue]);
            default:
                int intValue2 = ((Number) obj2).intValue();
                ((Number) obj3).intValue();
                return Integer.valueOf(this.f721o[intValue2]);
        }
    }
}
