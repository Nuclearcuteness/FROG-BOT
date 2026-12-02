package p121O0;

import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;

/* renamed from: O0.r */
/* loaded from: classes.dex */
public final class C3230r extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C3230r f11637o = new C3230r(2, 0);

    /* renamed from: p */
    public static final C3230r f11638p = new C3230r(2, 1);

    /* renamed from: q */
    public static final C3230r f11639q = new C3230r(2, 2);

    /* renamed from: r */
    public static final C3230r f11640r = new C3230r(2, 3);

    /* renamed from: s */
    public static final C3230r f11641s = new C3230r(2, 4);

    /* renamed from: t */
    public static final C3230r f11642t = new C3230r(2, 5);

    /* renamed from: u */
    public static final C3230r f11643u = new C3230r(2, 6);

    /* renamed from: v */
    public static final C3230r f11644v = new C3230r(2, 7);

    /* renamed from: w */
    public static final C3230r f11645w = new C3230r(2, 8);

    /* renamed from: x */
    public static final C3230r f11646x = new C3230r(2, 9);

    /* renamed from: y */
    public static final C3230r f11647y = new C3230r(2, 10);

    /* renamed from: n */
    public final /* synthetic */ int f11648n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3230r(int i8, int i9) {
        super(i8);
        this.f11648n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        String str;
        InterfaceC0906e interfaceC0906e;
        switch (this.f11648n) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList m2334t1 = AbstractC1147p.m2334t1(list);
                m2334t1.addAll(list2);
                return m2334t1;
            case 1:
                return (C0900B) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 3:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 4:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 5:
                C3220h c3220h = (C3220h) obj;
                int i8 = ((C3220h) obj2).f11591a;
                return c3220h;
            case 6:
                return (String) obj;
            case 7:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList m2334t12 = AbstractC1147p.m2334t1(list3);
                m2334t12.addAll(list4);
                return m2334t12;
            case 8:
                Float f8 = (Float) obj;
                ((Number) obj2).floatValue();
                return f8;
            case 9:
                C3213a c3213a = (C3213a) obj;
                C3213a c3213a2 = (C3213a) obj2;
                if (c3213a == null || (str = c3213a.f11578a) == null) {
                    str = c3213a2.f11578a;
                }
                if (c3213a == null || (interfaceC0906e = c3213a.f11579b) == null) {
                    interfaceC0906e = c3213a2.f11579b;
                }
                return new C3213a(str, interfaceC0906e);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
