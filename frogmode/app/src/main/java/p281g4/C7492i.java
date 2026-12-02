package p281g4;

import android.graphics.Bitmap;
import java.util.ArrayList;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p337m4.C10157k;
import p380r4.C10781h;
import p389s4.C10886h;

/* renamed from: g4.i */
/* loaded from: classes.dex */
public final class C7492i extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f30901q;

    /* renamed from: r */
    public final /* synthetic */ C10781h f30902r;

    /* renamed from: s */
    public final /* synthetic */ C7494k f30903s;

    /* renamed from: t */
    public final /* synthetic */ C10886h f30904t;

    /* renamed from: u */
    public final /* synthetic */ C7486c f30905u;

    /* renamed from: v */
    public final /* synthetic */ Bitmap f30906v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7492i(C10781h c10781h, C7494k c7494k, C10886h c10886h, C7486c c7486c, Bitmap bitmap, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30902r = c10781h;
        this.f30903s = c7494k;
        this.f30904t = c10886h;
        this.f30905u = c7486c;
        this.f30906v = bitmap;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7492i) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7492i(this.f30902r, this.f30903s, this.f30904t, this.f30905u, this.f30906v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f30901q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        ArrayList arrayList = this.f30903s.f30916i;
        boolean z8 = this.f30906v != null;
        C10781h c10781h = this.f30902r;
        C10157k c10157k = new C10157k(c10781h, arrayList, 0, c10781h, this.f30904t, this.f30905u, z8);
        this.f30901q = 1;
        Object m16260b = c10157k.m16260b(c10781h, this);
        return m16260b == enumC2975a ? enumC2975a : m16260b;
    }
}
