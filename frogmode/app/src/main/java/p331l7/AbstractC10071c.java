package p331l7;

import p041E6.C0900B;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p293h7.AbstractC7719z;
import p313j7.EnumC8943a;
import p322k7.InterfaceC9517h;
import p322k7.InterfaceC9519i;
import p333m0.AbstractC10108l;
import p340m7.C10225w;

/* renamed from: l7.c */
/* loaded from: classes.dex */
public abstract class AbstractC10071c {

    /* renamed from: a */
    public static final InterfaceC2717d[] f43195a = new InterfaceC2717d[0];

    /* renamed from: b */
    public static final C10225w f43196b = new C10225w("NULL");

    /* renamed from: c */
    public static final C10225w f43197c = new C10225w("UNINITIALIZED");

    /* renamed from: a */
    public static final Object m16025a(InterfaceC2717d interfaceC2717d, InterfaceC5040a interfaceC5040a, InterfaceC5045f interfaceC5045f, InterfaceC9519i interfaceC9519i, InterfaceC9517h[] interfaceC9517hArr) {
        C10088t c10088t = new C10088t(null, interfaceC5040a, interfaceC5045f, interfaceC9519i, interfaceC9517hArr);
        C10090v c10090v = new C10090v(interfaceC2717d, interfaceC2717d.mo620h());
        Object m16143v0 = AbstractC10108l.m16143v0(c10090v, c10090v, c10088t);
        return m16143v0 == EnumC2975a.f10724m ? m16143v0 : C0900B.f3255a;
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC9517h m16026b(InterfaceC10091w interfaceC10091w, AbstractC7719z abstractC7719z, int i8, EnumC8943a enumC8943a, int i9) {
        InterfaceC2723j interfaceC2723j = abstractC7719z;
        if ((i9 & 1) != 0) {
            interfaceC2723j = C2724k.f9706m;
        }
        if ((i9 & 2) != 0) {
            i8 = -3;
        }
        if ((i9 & 4) != 0) {
            enumC8943a = EnumC8943a.f37468m;
        }
        return interfaceC10091w.mo15729a(interfaceC2723j, i8, enumC8943a);
    }
}
