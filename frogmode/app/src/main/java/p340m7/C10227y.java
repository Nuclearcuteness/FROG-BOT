package p340m7;

import p093K6.InterfaceC2721h;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p293h7.InterfaceC7642I0;

/* renamed from: m7.y */
/* loaded from: classes.dex */
public final class C10227y extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C10227y f43616o = new C10227y(2, 0);

    /* renamed from: p */
    public static final C10227y f43617p = new C10227y(2, 1);

    /* renamed from: q */
    public static final C10227y f43618q = new C10227y(2, 2);

    /* renamed from: n */
    public final /* synthetic */ int f43619n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10227y(int i8, int i9) {
        super(i8);
        this.f43619n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f43619n) {
            case 0:
                InterfaceC2721h interfaceC2721h = (InterfaceC2721h) obj2;
                if (!(interfaceC2721h instanceof InterfaceC7642I0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? interfaceC2721h : Integer.valueOf(intValue + 1);
            case 1:
                InterfaceC7642I0 interfaceC7642I0 = (InterfaceC7642I0) obj;
                InterfaceC2721h interfaceC2721h2 = (InterfaceC2721h) obj2;
                if (interfaceC7642I0 != null) {
                    return interfaceC7642I0;
                }
                if (interfaceC2721h2 instanceof InterfaceC7642I0) {
                    return (InterfaceC7642I0) interfaceC2721h2;
                }
                return null;
            default:
                return (C10202A) obj;
        }
    }
}
