package p431x7;

import java.io.File;
import java.io.InputStream;
import kotlinx.serialization.KSerializer;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.C1146o;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p259d7.AbstractC6904o;
import p419w3.C11728C;
import p420w4.C11826u;
import p423w7.AbstractC11857n;
import p423w7.C11862s;
import p423w7.EnumC11845b;
import p437y4.C12234q;
import p437y4.C12243t;

/* renamed from: x7.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11914c implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f50364m;

    /* renamed from: n */
    public final /* synthetic */ Object f50365n;

    public /* synthetic */ C11914c(int i8, Object obj) {
        this.f50364m = i8;
        this.f50365n = obj;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f50365n;
        switch (this.f50364m) {
            case 0:
                AbstractC11857n abstractC11857n = (AbstractC11857n) obj;
                AbstractC5444k.m9028h(abstractC11857n, "node");
                C11934w c11934w = (C11934w) obj2;
                c11934w.mo19073N((String) AbstractC1147p.m2307S0(c11934w.f50400a), abstractC11857n);
                return c0900b;
            case 1:
                AbstractC11857n abstractC11857n2 = (AbstractC11857n) obj;
                AbstractC5444k.m9028h(abstractC11857n2, "it");
                ((C5457x) obj2).f22113m = abstractC11857n2;
                return c0900b;
            case 2:
                InputStream inputStream = (InputStream) obj;
                C11862s c11862s = ((C12234q) obj2).f51676b;
                KSerializer serializer = C12243t.Companion.serializer();
                EnumC11845b[] enumC11845bArr = EnumC11845b.f50141m;
                AbstractC5444k.m9028h(inputStream, "stream");
                AbstractC5444k.m9028h(serializer, "deserializer");
                C11905E c11905e = new C11905E(new C11728C(inputStream), new char[16384]);
                EnumC11845b[] enumC11845bArr2 = EnumC11845b.f50141m;
                if (c11905e.m19112x() == 8) {
                    c11905e.m19101g((byte) 8);
                    return AbstractC6904o.m12199B0(AbstractC6904o.m12205r0(AbstractC6904o.m12203p0(new C1146o(3, new C11930s(c11862s, c11905e, serializer))), new C11826u(9)));
                }
                c11905e.m19110s((byte) 8, true);
                throw null;
            default:
                String str = (String) ((C0911j) obj).f3268m;
                return str + "=" + new File((File) obj2, str).length();
        }
    }
}
