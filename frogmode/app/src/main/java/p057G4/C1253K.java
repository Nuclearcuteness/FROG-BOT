package p057G4;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0914m;
import p050F6.AbstractC1145n;
import p095L.C2770w;
import p100L4.C2792A;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p136P7.C3591m;
import p150R4.C3797K2;
import p150R4.C3859a1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p193W4.C5271I;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p219Z4.C5811O;
import p219Z4.C5837u;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;

/* renamed from: G4.K */
/* loaded from: classes3.dex */
public final class C1253K {

    /* renamed from: a */
    public static final C1253K f4351a = new C1253K();

    /* JADX WARN: Removed duplicated region for block: B:13:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2664a(InputStream inputStream, OutputStream outputStream, String str, C1262U c1262u, byte[] bArr, C3859a1 c3859a1, C5271I c5271i, C5837u c5837u, AbstractC3097c abstractC3097c) {
        C1251I c1251i;
        Object obj;
        int i8;
        Object obj2;
        Throwable th;
        InputStream inputStream2;
        InterfaceC5044e interfaceC5044e;
        OutputStream outputStream2;
        C1289r c1289r;
        C1250H c1250h;
        C1289r c1289r2;
        InputStream inputStream3;
        OutputStream outputStream3;
        byte[] bArr2;
        if (abstractC3097c instanceof C1251I) {
            c1251i = (C1251I) abstractC3097c;
            int i9 = c1251i.f4341w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1251i.f4341w = i9 - Integer.MIN_VALUE;
                obj = c1251i.f4339u;
                Object obj3 = EnumC2975a.f10724m;
                i8 = c1251i.f4341w;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C1289r c1289r3 = new C1289r(str, c1262u, bArr);
                    C1250H c1250h2 = C1250H.f4332a;
                    C3591m c3591m = C3591m.f12992p;
                    C1262U c1262u2 = c1289r3.f4413b;
                    byte[] bArr3 = c1262u2.f4360b;
                    AbstractC5444k.m9028h(bArr3, "publicKey");
                    byte[] bArr4 = c1289r3.f4414c;
                    AbstractC5444k.m9028h(bArr4, "nonce");
                    byte[] digest = MessageDigest.getInstance("SHA-256").digest(AbstractC1145n.m2282p0(bArr3, bArr4));
                    AbstractC5444k.m9027g(digest, "digest(...)");
                    C3591m m5116v = C2792A.m5116v(digest);
                    String str2 = c1289r3.f4412a;
                    C1250H.m2663c(outputStream, new C1278g(m5116v, str2));
                    InterfaceC1261T m2662b = C1250H.m2662b(inputStream);
                    C1288q c1288q = (C1288q) (!(m2662b instanceof C1288q) ? null : m2662b);
                    if (c1288q == null) {
                        throw new C1263V(AbstractC5147m.m8444o("Expected ", AbstractC5458y.m9035a(C1288q.class).m9017c(), " but received ", AbstractC5458y.m9035a(m2662b.getClass()).m9017c()));
                    }
                    c1289r3.m2675a(EnumC1290s.f4423m);
                    int i10 = c1288q.f4407a;
                    if (i10 != 1) {
                        c1289r3.m2676b("Unsupported protocol version " + i10);
                        throw null;
                    }
                    try {
                        byte[] mo6604r = c1288q.f4408b.mo6604r();
                        C1256N.m2670e(mo6604r);
                        obj2 = mo6604r;
                    } catch (Throwable th2) {
                        obj2 = AbstractC4759u.m7903z(th2);
                    }
                    if (C0914m.m1988a(obj2) != null) {
                        c1289r3.m2676b("The TV sent an invalid public key");
                        throw null;
                    }
                    byte[] bArr5 = (byte[]) obj2;
                    byte[] mo6604r2 = c1288q.f4409c.mo6604r();
                    th = null;
                    if (mo6604r2.length != 16) {
                        c1289r3.m2676b("The TV's nonce is the wrong length");
                        throw null;
                    }
                    boolean m9023c = AbstractC5444k.m9023c(str2, "mal");
                    String str3 = c1288q.f4411e;
                    if (m9023c && (str3 == null || AbstractC7049p.m12354c1(str3))) {
                        c1289r3.m2676b("The TV did not supply a PKCE challenge");
                        throw null;
                    }
                    c1289r3.f4418g = c1288q.f4410d;
                    c1289r3.f4419h = str3;
                    byte[] bArr6 = c1262u2.f4359a;
                    byte[] bArr7 = c1262u2.f4360b;
                    C2770w m2666a = C1256N.m2666a(bArr6, bArr5, C1256N.m2671f(bArr7, bArr5, bArr4, mo6604r2, str2));
                    c1289r3.f4420i = (byte[]) m2666a.f9798n;
                    c1289r3.f4417f = (String) m2666a.f9799o;
                    c1289r3.f4416e = EnumC1290s.f4424n;
                    C3591m c3591m2 = C3591m.f12992p;
                    C1250H.m2663c(outputStream, new C1296y(C2792A.m5116v(bArr7), C2792A.m5116v(bArr4)));
                    String str4 = c1289r3.f4417f;
                    if (str4 == null) {
                        throw new C1263V("No code was derived");
                    }
                    String str5 = c1289r3.f4418g;
                    if (str5 == null) {
                        str5 = "";
                    }
                    c3859a1.mo3i(str4, str5);
                    inputStream2 = inputStream;
                    c1251i.f4334p = inputStream2;
                    c1251i.f4335q = outputStream;
                    interfaceC5044e = c5837u;
                    c1251i.f4336r = interfaceC5044e;
                    c1251i.f4337s = c1289r3;
                    c1251i.f4341w = 1;
                    obj = c5271i.mo350c(c1251i);
                    if (obj != obj3) {
                        outputStream2 = outputStream;
                        c1289r = c1289r3;
                    }
                    return obj3;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c1289r = c1251i.f4338t;
                    outputStream3 = (OutputStream) c1251i.f4337s;
                    c1250h = (C1250H) c1251i.f4336r;
                    c1289r2 = (C1289r) c1251i.f4335q;
                    inputStream3 = c1251i.f4334p;
                    AbstractC4759u.m7881Y(obj);
                    th = null;
                    InterfaceC1255M interfaceC1255M = (InterfaceC1255M) obj;
                    c1289r.getClass();
                    AbstractC5444k.m9028h(interfaceC1255M, "credential");
                    c1289r.m2675a(EnumC1290s.f4425o);
                    bArr2 = c1289r.f4420i;
                    if (bArr2 != null) {
                        c1289r.m2676b("No session key");
                        throw th;
                    }
                    Charset charset = AbstractC7034a.f28352a;
                    byte[] bytes = c1289r.f4412a.getBytes(charset);
                    AbstractC5444k.m9027g(bytes, "getBytes(...)");
                    byte[] bytes2 = C1250H.f4333b.m19039c(InterfaceC1255M.Companion.serializer(), interfaceC1255M).getBytes(charset);
                    AbstractC5444k.m9027g(bytes2, "getBytes(...)");
                    SecureRandom secureRandom = c1289r.f4415d;
                    AbstractC5444k.m9028h(secureRandom, "random");
                    byte[] bArr8 = new byte[12];
                    secureRandom.nextBytes(bArr8);
                    Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                    cipher.init(1, new SecretKeySpec(bArr2, "AES"), new GCMParameterSpec(128, bArr8));
                    cipher.updateAAD(bytes);
                    byte[] doFinal = cipher.doFinal(bytes2);
                    AbstractC5444k.m9027g(doFinal, "doFinal(...)");
                    EnumC1290s enumC1290s = EnumC1290s.f4426p;
                    c1289r.f4416e = enumC1290s;
                    C3591m c3591m3 = C3591m.f12992p;
                    C1284m c1284m = new C1284m(C2792A.m5116v(bArr8), C2792A.m5116v(doFinal));
                    c1250h.getClass();
                    C1250H.m2663c(outputStream3, c1284m);
                    C1250H c1250h3 = C1250H.f4332a;
                    InterfaceC1261T m2662b2 = C1250H.m2662b(inputStream3);
                    C1275d0 c1275d0 = (C1275d0) (!(m2662b2 instanceof C1275d0) ? th : m2662b2);
                    if (c1275d0 == null) {
                        throw new C1263V(AbstractC5147m.m8444o("Expected ", AbstractC5458y.m9035a(C1275d0.class).m9017c(), " but received ", AbstractC5458y.m9035a(m2662b2.getClass()).m9017c()));
                    }
                    c1289r2.getClass();
                    c1289r2.m2675a(enumC1290s);
                    if (c1275d0.f4396a) {
                        c1289r2.f4416e = EnumC1290s.f4427q;
                        return C0900B.f3255a;
                    }
                    String str6 = c1275d0.f4397b;
                    if (str6 == null) {
                        str6 = "The TV rejected the credential";
                    }
                    c1289r2.m2676b(str6);
                    throw th;
                }
                c1289r = (C1289r) c1251i.f4337s;
                InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) c1251i.f4336r;
                outputStream2 = (OutputStream) c1251i.f4335q;
                InputStream inputStream4 = c1251i.f4334p;
                AbstractC4759u.m7881Y(obj);
                interfaceC5044e = interfaceC5044e2;
                inputStream2 = inputStream4;
                th = null;
                if (((Boolean) obj).booleanValue()) {
                    try {
                        C1250H c1250h4 = C1250H.f4332a;
                        C1250H.m2663c(outputStream2, new C1281j(false));
                    } catch (Throwable th3) {
                        AbstractC4759u.m7903z(th3);
                    }
                    c1289r.getClass();
                    c1289r.f4416e = EnumC1290s.f4428r;
                    throw new C1263V("The code was declined on this phone");
                }
                c1250h = C1250H.f4332a;
                c1289r.getClass();
                EnumC1290s enumC1290s2 = EnumC1290s.f4424n;
                c1289r.m2675a(enumC1290s2);
                c1289r.f4422k = true;
                if (c1289r.f4421j) {
                    c1289r.f4416e = EnumC1290s.f4425o;
                }
                C1250H.m2663c(outputStream2, new C1281j(true));
                InterfaceC1261T m2662b3 = C1250H.m2662b(inputStream2);
                C1281j c1281j = (C1281j) (!(m2662b3 instanceof C1281j) ? th : m2662b3);
                if (c1281j == null) {
                    throw new C1263V(AbstractC5147m.m8444o("Expected ", AbstractC5458y.m9035a(C1281j.class).m9017c(), " but received ", AbstractC5458y.m9035a(m2662b3.getClass()).m9017c()));
                }
                c1289r.m2675a(enumC1290s2);
                if (!c1281j.f4401a) {
                    c1289r.m2676b("The TV declined the code");
                    throw th;
                }
                c1289r.f4421j = true;
                if (c1289r.f4422k) {
                    c1289r.f4416e = EnumC1290s.f4425o;
                }
                String str7 = c1289r.f4419h;
                c1251i.f4334p = inputStream2;
                c1251i.f4335q = c1289r;
                c1251i.f4336r = c1250h;
                c1251i.f4337s = outputStream2;
                c1251i.f4338t = c1289r;
                c1251i.f4341w = 2;
                obj = interfaceC5044e.mo3i(str7, c1251i);
                if (obj != obj3) {
                    c1289r2 = c1289r;
                    inputStream3 = inputStream2;
                    outputStream3 = outputStream2;
                    InterfaceC1255M interfaceC1255M2 = (InterfaceC1255M) obj;
                    c1289r.getClass();
                    AbstractC5444k.m9028h(interfaceC1255M2, "credential");
                    c1289r.m2675a(EnumC1290s.f4425o);
                    bArr2 = c1289r.f4420i;
                    if (bArr2 != null) {
                    }
                }
                return obj3;
            }
        }
        c1251i = new C1251I(this, abstractC3097c);
        obj = c1251i.f4339u;
        Object obj32 = EnumC2975a.f10724m;
        i8 = c1251i.f4341w;
        if (i8 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x032d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Type inference failed for: r1v19, types: [G4.Z, V6.e, java.io.OutputStream, java.lang.String] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2665b(InputStream inputStream, OutputStream outputStream, String str, C1262U c1262u, byte[] bArr, String str2, C3797K2 c3797k2, C5271I c5271i, C5811O c5811o, AbstractC3097c abstractC3097c) {
        C1252J c1252j;
        Object obj;
        int i8;
        Throwable th;
        String str3;
        Object obj2;
        InputStream inputStream2;
        OutputStream outputStream2;
        String str4;
        String str5;
        C1267Z c1267z;
        InterfaceC5044e interfaceC5044e;
        Object m7903z;
        Object m7903z2;
        String str6;
        OutputStream outputStream3;
        String str7;
        Exception exc;
        String message;
        if (abstractC3097c instanceof C1252J) {
            c1252j = (C1252J) abstractC3097c;
            int i9 = c1252j.f4350x;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1252j.f4350x = i9 - Integer.MIN_VALUE;
                obj = c1252j.f4348v;
                Object obj3 = EnumC2975a.f10724m;
                i8 = c1252j.f4350x;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C1267Z c1267z2 = new C1267Z(str, c1262u, bArr, str2);
                    C1250H c1250h = C1250H.f4332a;
                    InterfaceC1261T m2662b = C1250H.m2662b(inputStream);
                    C1278g c1278g = (C1278g) (!(m2662b instanceof C1278g) ? null : m2662b);
                    if (c1278g == null) {
                        throw new C1263V(AbstractC5147m.m8444o("Expected ", AbstractC5458y.m9035a(C1278g.class).m9017c(), " but received ", AbstractC5458y.m9035a(m2662b.getClass()).m9017c()));
                    }
                    c1267z2.m2673a(EnumC1269a0.f4386m);
                    int i10 = c1278g.f4398a;
                    if (i10 != 1) {
                        c1267z2.m2674b("Unsupported protocol version " + i10);
                        throw null;
                    }
                    Set set = c1267z2.f4379e;
                    String str8 = c1278g.f4399b;
                    if (!set.contains(str8)) {
                        c1267z2.m2674b("This build cannot pair " + str8);
                        throw null;
                    }
                    c1267z2.f4382h = c1278g.f4400c.mo6604r();
                    c1267z2.f4381g = str8;
                    EnumC1269a0 enumC1269a0 = EnumC1269a0.f4387n;
                    c1267z2.f4380f = enumC1269a0;
                    C3591m c3591m = C3591m.f12992p;
                    C1262U c1262u2 = c1267z2.f4376b;
                    th = null;
                    C3591m m5116v = C2792A.m5116v(c1262u2.f4360b);
                    byte[] bArr2 = c1267z2.f4377c;
                    str3 = "mal";
                    C1250H.m2663c(outputStream, new C1288q(m5116v, C2792A.m5116v(bArr2), c1267z2.f4375a, AbstractC5444k.m9023c(str8, "mal") ? c1267z2.f4378d : null));
                    InterfaceC1261T m2662b2 = C1250H.m2662b(inputStream);
                    C1296y c1296y = (C1296y) (!(m2662b2 instanceof C1296y) ? null : m2662b2);
                    if (c1296y == null) {
                        throw new C1263V(AbstractC5147m.m8444o("Expected ", AbstractC5458y.m9035a(C1296y.class).m9017c(), " but received ", AbstractC5458y.m9035a(m2662b2.getClass()).m9017c()));
                    }
                    c1267z2.m2673a(enumC1269a0);
                    byte[] bArr3 = c1267z2.f4382h;
                    if (bArr3 == null) {
                        c1267z2.m2674b("No commitment recorded");
                        throw null;
                    }
                    try {
                        byte[] mo6604r = c1296y.f4431a.mo6604r();
                        C1256N.m2670e(mo6604r);
                        obj2 = mo6604r;
                    } catch (Throwable th2) {
                        obj2 = AbstractC4759u.m7903z(th2);
                    }
                    if (C0914m.m1988a(obj2) != null) {
                        c1267z2.m2674b("Initiator sent an invalid public key");
                        throw null;
                    }
                    byte[] bArr4 = (byte[]) obj2;
                    byte[] mo6604r2 = c1296y.f4432b.mo6604r();
                    if (mo6604r2.length != 16) {
                        c1267z2.m2674b("Initiator nonce is the wrong length");
                        throw null;
                    }
                    byte[] digest = MessageDigest.getInstance("SHA-256").digest(AbstractC1145n.m2282p0(bArr4, mo6604r2));
                    AbstractC5444k.m9027g(digest, "digest(...)");
                    if (digest.length == bArr3.length) {
                        int length = digest.length;
                        int i11 = 0;
                        for (int i12 = 0; i12 < length; i12++) {
                            i11 |= digest[i12] ^ bArr3[i12];
                        }
                        if (i11 == 0) {
                            byte[] bArr5 = c1262u2.f4359a;
                            String str9 = c1267z2.f4381g;
                            if (str9 == null) {
                                c1267z2.m2674b("No service negotiated");
                                throw null;
                            }
                            C2770w m2666a = C1256N.m2666a(bArr5, bArr4, C1256N.m2671f(bArr4, c1262u2.f4360b, mo6604r2, bArr2, str9));
                            c1267z2.f4383i = (byte[]) m2666a.f9798n;
                            c1267z2.f4380f = EnumC1269a0.f4388o;
                            Object obj4 = (String) m2666a.f9799o;
                            if (obj4 == null) {
                                throw new C1263V("No code was derived");
                            }
                            String str10 = c1267z2.f4381g;
                            if (str10 == null) {
                                throw new C1263V("No service was negotiated");
                            }
                            c3797k2.mo3i(obj4, str10);
                            inputStream2 = inputStream;
                            c1252j.f4342p = inputStream2;
                            c1252j.f4343q = outputStream;
                            c1252j.f4344r = str2;
                            c1252j.f4345s = c5811o;
                            c1252j.f4346t = c1267z2;
                            c1252j.f4347u = str10;
                            c1252j.f4350x = 1;
                            obj = c5271i.mo350c(c1252j);
                            if (obj != obj3) {
                                outputStream2 = outputStream;
                                str4 = str2;
                                str5 = str10;
                                c1267z = c1267z2;
                                interfaceC5044e = c5811o;
                            }
                            return obj3;
                        }
                    }
                    c1267z2.m2674b("Opened key does not match the commitment");
                    throw null;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    outputStream3 = (OutputStream) c1252j.f4342p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        C1250H c1250h2 = C1250H.f4332a;
                        C1250H.m2663c(outputStream3, new C1275d0(true, null));
                        return C0900B.f3255a;
                    } catch (Exception e3) {
                        e = e3;
                        outputStream2 = outputStream3;
                        exc = e;
                        try {
                            C1250H c1250h3 = C1250H.f4332a;
                            message = exc.getMessage();
                            if (message == null) {
                            }
                            C1250H.m2663c(outputStream2, new C1275d0(false, message));
                            throw exc;
                        } catch (Throwable th3) {
                            AbstractC4759u.m7903z(th3);
                            throw exc;
                        }
                    }
                }
                str5 = c1252j.f4347u;
                c1267z = c1252j.f4346t;
                interfaceC5044e = c1252j.f4345s;
                str4 = c1252j.f4344r;
                outputStream2 = c1252j.f4343q;
                InputStream inputStream3 = (InputStream) c1252j.f4342p;
                AbstractC4759u.m7881Y(obj);
                str3 = "mal";
                inputStream2 = inputStream3;
                th = null;
                if (((Boolean) obj).booleanValue()) {
                    try {
                        C1250H c1250h4 = C1250H.f4332a;
                        C1250H.m2663c(outputStream2, new C1281j(false));
                    } catch (Throwable th4) {
                        AbstractC4759u.m7903z(th4);
                    }
                    c1267z.getClass();
                    c1267z.f4380f = EnumC1269a0.f4391r;
                    throw new C1263V("The code was declined on this television");
                }
                C1250H c1250h5 = C1250H.f4332a;
                c1267z.getClass();
                EnumC1269a0 enumC1269a02 = EnumC1269a0.f4388o;
                c1267z.m2673a(enumC1269a02);
                c1267z.f4385k = true;
                if (c1267z.f4384j) {
                    c1267z.f4380f = EnumC1269a0.f4389p;
                }
                C1250H.m2663c(outputStream2, new C1281j(true));
                InterfaceC1261T m2662b3 = C1250H.m2662b(inputStream2);
                C1281j c1281j = (C1281j) (!(m2662b3 instanceof C1281j) ? th : m2662b3);
                if (c1281j == null) {
                    throw new C1263V(AbstractC5147m.m8444o("Expected ", AbstractC5458y.m9035a(C1281j.class).m9017c(), " but received ", AbstractC5458y.m9035a(m2662b3.getClass()).m9017c()));
                }
                c1267z.m2673a(enumC1269a02);
                if (!c1281j.f4401a) {
                    c1267z.m2674b("The phone declined the code");
                    throw null;
                }
                c1267z.f4384j = true;
                if (c1267z.f4385k) {
                    c1267z.f4380f = EnumC1269a0.f4389p;
                }
                InterfaceC1261T m2662b4 = C1250H.m2662b(inputStream2);
                C1284m c1284m = (C1284m) (!(m2662b4 instanceof C1284m) ? th : m2662b4);
                if (c1284m == null) {
                    throw new C1263V(AbstractC5147m.m8444o("Expected ", AbstractC5458y.m9035a(C1284m.class).m9017c(), " but received ", AbstractC5458y.m9035a(m2662b4.getClass()).m9017c()));
                }
                c1267z.m2673a(EnumC1269a0.f4389p);
                byte[] bArr6 = c1267z.f4383i;
                if (bArr6 == null) {
                    c1267z.m2674b("No session key");
                    throw th;
                }
                try {
                    str7 = c1267z.f4381g;
                } catch (Throwable th5) {
                    m7903z = AbstractC4759u.m7903z(th5);
                }
                if (str7 == null) {
                    c1267z.m2674b("No service negotiated");
                    throw th;
                }
                byte[] bytes = str7.getBytes(AbstractC7034a.f28352a);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                m7903z = C1256N.m2669d(bArr6, bytes, new C1262U(c1284m.f4402a.mo6604r(), c1284m.f4403b.mo6604r(), 1));
                if (C0914m.m1988a(m7903z) != null) {
                    c1267z.m2674b("Credential failed authentication");
                    throw th;
                }
                try {
                    m7903z2 = (InterfaceC1255M) C1250H.f4333b.m19038b(new String((byte[]) m7903z, AbstractC7034a.f28352a), InterfaceC1255M.Companion.serializer());
                } catch (Throwable th6) {
                    m7903z2 = AbstractC4759u.m7903z(th6);
                }
                if (C0914m.m1988a(m7903z2) != null) {
                    c1267z.m2674b("Credential payload was unreadable");
                    throw th;
                }
                InterfaceC1255M interfaceC1255M = (InterfaceC1255M) m7903z2;
                if (interfaceC1255M instanceof C1272c) {
                    str6 = "anilist";
                } else {
                    if (!(interfaceC1255M instanceof C1293v)) {
                        throw new C0907f();
                    }
                    str6 = str3;
                }
                String str11 = c1267z.f4381g;
                if (str11 == null) {
                    c1267z.m2674b("No service negotiated");
                    throw th;
                }
                if (!str6.equals(str11)) {
                    String str12 = c1267z.f4381g;
                    if (str12 == null) {
                        c1267z.m2674b("No service negotiated");
                        throw null;
                    }
                    c1267z.m2674b("Credential is for " + str6 + ", not " + str12);
                    throw null;
                }
                c1267z.f4380f = EnumC1269a0.f4390q;
                try {
                    C1264W c1264w = new C1264W(interfaceC1255M, str5, str4);
                    c1252j.f4342p = outputStream2;
                    ?? r12 = th;
                    c1252j.f4343q = r12;
                    c1252j.f4344r = r12;
                    c1252j.f4345s = r12;
                    c1252j.f4346t = r12;
                    c1252j.f4347u = r12;
                    c1252j.f4350x = 2;
                    if (interfaceC5044e.mo3i(c1264w, c1252j) != obj3) {
                        outputStream3 = outputStream2;
                        C1250H c1250h22 = C1250H.f4332a;
                        C1250H.m2663c(outputStream3, new C1275d0(true, null));
                        return C0900B.f3255a;
                    }
                    return obj3;
                } catch (Exception e8) {
                    e = e8;
                    exc = e;
                    C1250H c1250h32 = C1250H.f4332a;
                    message = exc.getMessage();
                    if (message == null) {
                        message = "The television could not store the account";
                    }
                    C1250H.m2663c(outputStream2, new C1275d0(false, message));
                    throw exc;
                }
            }
        }
        c1252j = new C1252J(this, abstractC3097c);
        obj = c1252j.f4348v;
        Object obj32 = EnumC2975a.f10724m;
        i8 = c1252j.f4350x;
        if (i8 != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }
}
