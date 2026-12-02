package p009B0;

import android.util.SparseArray;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.HashMap;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p000A.C0000a;
import p000A.C0001b;
import p000A.C0002c;
import p000A.C0005f;
import p000A.C0006g;
import p000A.C0009j;
import p000A.C0010k;
import p000A.InterfaceC0011l;
import p016B7.AbstractC0387c;
import p025C7.C0471c;
import p035E.C0666X;
import p050F6.AbstractC1147p;
import p062H0.C1351G;
import p062H0.C1353I;
import p062H0.C1406s;
import p068H7.C1497g;
import p070I0.C1660z;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p136P7.InterfaceC3573I;
import p154S.AbstractC4028u;
import p154S.C4004B;
import p154S.C4005C;
import p154S.C4015h;
import p159S4.AbstractC4069E1;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p199X1.AbstractC5617G;
import p199X1.C5618a;
import p206Y.C5707d;
import p236b2.C6329o;
import p236b2.C6332r;
import p236b2.C6334t;
import p236b2.InterfaceC6331q;
import p247c4.C6491A;
import p247c4.C6505n;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10548x;
import p384s.C10833m;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;
import p449z7.C12486g;

/* renamed from: B0.z */
/* loaded from: classes.dex */
public final class C0309z implements InterfaceC6331q {

    /* renamed from: a */
    public boolean f1002a;

    /* renamed from: b */
    public Object f1003b;

    /* renamed from: c */
    public Object f1004c = AbstractC11365d.m18570a(0.0f);

    /* renamed from: d */
    public Object f1005d = new ArrayList();

    /* renamed from: e */
    public Object f1006e;

    /* JADX WARN: Multi-variable type inference failed */
    public C0309z(InterfaceC5040a interfaceC5040a, boolean z8) {
        this.f1002a = z8;
        this.f1003b = (AbstractC5445l) interfaceC5040a;
    }

    /* renamed from: l */
    public static int m759l(C6329o c6329o, int i8) {
        int hashCode = c6329o.f25565b.hashCode() + (c6329o.f25564a * 31);
        if (i8 < 2) {
            long m7225k = AbstractC4069E1.m7225k(c6329o.m10898d());
            return (hashCode * 31) + ((int) (m7225k ^ (m7225k >>> 32)));
        }
        return c6329o.m10898d().hashCode() + (hashCode * 31);
    }

    /* renamed from: o */
    public static C6329o m760o(int i8, DataInputStream dataInputStream) {
        C6332r m3215a;
        int readInt = dataInputStream.readInt();
        String readUTF = dataInputStream.readUTF();
        if (i8 < 2) {
            long readLong = dataInputStream.readLong();
            C2770w c2770w = new C2770w(26);
            C2770w.m5031H(c2770w, readLong);
            m3215a = C6332r.f25574c.m10911a(c2770w);
        } else {
            m3215a = C1497g.m3215a(dataInputStream);
        }
        return new C6329o(readInt, readUTF, m3215a);
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: a */
    public void mo761a(C6329o c6329o) {
        this.f1002a = true;
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: b */
    public boolean mo762b() {
        C6505n c6505n = (C6505n) this.f1005d;
        return ((File) c6505n.f26245m).exists() || ((File) c6505n.f26246n).exists();
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: c */
    public void mo763c(HashMap hashMap) {
        if (this.f1002a) {
            mo764d(hashMap);
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: d */
    public void mo764d(HashMap hashMap) {
        C6505n c6505n = (C6505n) this.f1005d;
        DataOutputStream dataOutputStream = null;
        try {
            C5618a m11363o = c6505n.m11363o();
            C6334t c6334t = (C6334t) this.f1006e;
            if (c6334t == null) {
                this.f1006e = new C6334t(m11363o);
            } else {
                c6334t.m10913b(m11363o);
            }
            DataOutputStream dataOutputStream2 = new DataOutputStream((C6334t) this.f1006e);
            try {
                dataOutputStream2.writeInt(2);
                dataOutputStream2.writeInt(0);
                dataOutputStream2.writeInt(hashMap.size());
                int i8 = 0;
                for (C6329o c6329o : hashMap.values()) {
                    dataOutputStream2.writeInt(c6329o.f25564a);
                    dataOutputStream2.writeUTF(c6329o.f25565b);
                    C1497g.m3216b(c6329o.m10898d(), dataOutputStream2);
                    i8 += m759l(c6329o, 2);
                }
                dataOutputStream2.writeInt(i8);
                dataOutputStream2.close();
                ((File) c6505n.f26246n).delete();
                String str = AbstractC5617G.f22445a;
                this.f1002a = false;
            } catch (Throwable th) {
                th = th;
                dataOutputStream = dataOutputStream2;
                AbstractC5617G.m9294g(dataOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: f */
    public void mo766f(C6329o c6329o, boolean z8) {
        this.f1002a = true;
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: g */
    public void mo767g(HashMap hashMap, SparseArray sparseArray) {
        BufferedInputStream bufferedInputStream;
        DataInputStream dataInputStream;
        AbstractC3489c.m6426F(!this.f1002a);
        C6505n c6505n = (C6505n) this.f1005d;
        File file = (File) c6505n.f26245m;
        File file2 = (File) c6505n.f26245m;
        boolean exists = file.exists();
        File file3 = (File) c6505n.f26246n;
        if (exists || file3.exists()) {
            DataInputStream dataInputStream2 = null;
            try {
                if (file3.exists()) {
                    file2.delete();
                    file3.renameTo(file2);
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file2));
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        Cipher cipher = (Cipher) this.f1003b;
                        if (cipher != null) {
                            byte[] bArr = new byte[16];
                            dataInputStream.readFully(bArr);
                            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                            try {
                                SecretKeySpec secretKeySpec = (SecretKeySpec) this.f1004c;
                                String str = AbstractC5617G.f22445a;
                                cipher.init(2, secretKeySpec, ivParameterSpec);
                                dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, cipher));
                            } catch (InvalidAlgorithmParameterException e3) {
                                e = e3;
                                throw new IllegalStateException(e);
                            } catch (InvalidKeyException e8) {
                                e = e8;
                                throw new IllegalStateException(e);
                            }
                        }
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i8 = 0;
                    for (int i9 = 0; i9 < readInt2; i9++) {
                        C6329o m760o = m760o(readInt, dataInputStream);
                        String str2 = m760o.f25565b;
                        hashMap.put(str2, m760o);
                        sparseArray.put(m760o.f25564a, str2);
                        i8 += m759l(m760o, readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z8 = dataInputStream.read() == -1;
                    if (readInt3 == i8 && z8) {
                        AbstractC5617G.m9294g(dataInputStream);
                        return;
                    }
                }
                AbstractC5617G.m9294g(dataInputStream);
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    AbstractC5617G.m9294g(dataInputStream2);
                }
                hashMap.clear();
                sparseArray.clear();
                file2.delete();
                file3.delete();
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    AbstractC5617G.m9294g(dataInputStream2);
                }
                throw th;
            }
            hashMap.clear();
            sparseArray.clear();
            file2.delete();
            file3.delete();
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: h */
    public void mo768h() {
        C6505n c6505n = (C6505n) this.f1005d;
        ((File) c6505n.f26245m).delete();
        ((File) c6505n.f26246n).delete();
    }

    /* renamed from: i */
    public void m769i() {
        synchronized (((C12486g) this.f1006e)) {
            if (this.f1002a) {
                return;
            }
            this.f1002a = true;
            AbstractC0387c.m934d((InterfaceC3573I) this.f1004c);
            try {
                ((C0471c) this.f1003b).m1179a();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: j */
    public void m770j(C1353I c1353i, float f8, long j8) {
        float floatValue = ((Number) ((C11363c) this.f1004c).m18567d()).floatValue();
        if (floatValue > 0.0f) {
            long m17061c = C10548x.m17061c(floatValue, j8);
            if (!this.f1002a) {
                AbstractC10303E.m16451e(c1353i, m17061c, f8, 0L, null, 124);
                return;
            }
            float m16555e = C10336f.m16555e(c1353i.mo2902c());
            float m16552b = C10336f.m16552b(c1353i.mo2902c());
            C6491A c6491a = c1353i.f4678m.f45701n;
            long m11270B = c6491a.m11270B();
            c6491a.m11306w().mo17011m();
            try {
                ((C0307x) c6491a.f26214n).m739r(0.0f, 0.0f, m16555e, m16552b, 1);
                AbstractC10303E.m16451e(c1353i, m17061c, f8, 0L, null, 124);
            } finally {
                AbstractC10303E.m16438B(c6491a, m11270B);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [V6.a, W6.l] */
    /* renamed from: k */
    public void m771k(InterfaceC0011l interfaceC0011l, InterfaceC7631D interfaceC7631D) {
        boolean z8 = interfaceC0011l instanceof C0009j;
        ArrayList arrayList = (ArrayList) this.f1005d;
        if (z8) {
            arrayList.add(interfaceC0011l);
        } else if (interfaceC0011l instanceof C0010k) {
            arrayList.remove(((C0010k) interfaceC0011l).f15a);
        } else if (interfaceC0011l instanceof C0005f) {
            arrayList.add(interfaceC0011l);
        } else if (interfaceC0011l instanceof C0006g) {
            arrayList.remove(((C0006g) interfaceC0011l).f8a);
        } else if (interfaceC0011l instanceof C0001b) {
            arrayList.add(interfaceC0011l);
        } else if (interfaceC0011l instanceof C0002c) {
            arrayList.remove(((C0002c) interfaceC0011l).m1a());
        } else if (!(interfaceC0011l instanceof C0000a)) {
            return;
        } else {
            arrayList.remove(((C0000a) interfaceC0011l).m0a());
        }
        InterfaceC0011l interfaceC0011l2 = (InterfaceC0011l) AbstractC1147p.m2308T0(arrayList);
        if (AbstractC5444k.m9023c((InterfaceC0011l) this.f1006e, interfaceC0011l2)) {
            return;
        }
        if (interfaceC0011l2 != null) {
            C4015h c4015h = (C4015h) ((AbstractC5445l) this.f1003b).mo15a();
            float f8 = z8 ? c4015h.f14749c : interfaceC0011l instanceof C0005f ? c4015h.f14748b : interfaceC0011l instanceof C0001b ? c4015h.f14747a : 0.0f;
            C11326B0 c11326b0 = AbstractC4028u.f14791a;
            boolean z9 = interfaceC0011l2 instanceof C0009j;
            C11326B0 c11326b02 = AbstractC4028u.f14791a;
            if (!z9) {
                if (interfaceC0011l2 instanceof C0005f) {
                    c11326b02 = new C11326B0(45, AbstractC11323A.f48061d, 2);
                } else if (interfaceC0011l2 instanceof C0001b) {
                    c11326b02 = new C11326B0(45, AbstractC11323A.f48061d, 2);
                }
            }
            AbstractC7635F.m13243x(interfaceC7631D, null, null, new C4004B(this, f8, c11326b02, null), 3);
        } else {
            InterfaceC0011l interfaceC0011l3 = (InterfaceC0011l) this.f1006e;
            C11326B0 c11326b03 = AbstractC4028u.f14791a;
            boolean z10 = interfaceC0011l3 instanceof C0009j;
            C11326B0 c11326b04 = AbstractC4028u.f14791a;
            if (!z10 && !(interfaceC0011l3 instanceof C0005f) && (interfaceC0011l3 instanceof C0001b)) {
                c11326b04 = new C11326B0(150, AbstractC11323A.f48061d, 2);
            }
            AbstractC7635F.m13243x(interfaceC7631D, null, null, new C4005C(this, c11326b04, null), 3);
        }
        this.f1006e = interfaceC0011l2;
    }

    /* renamed from: m */
    public int m772m(C2770w c2770w, C1660z c1660z, boolean z8) {
        boolean z9;
        C6491A c6491a;
        C1406s c1406s = (C1406s) this.f1006e;
        if (this.f1002a) {
            return AbstractC0277H.m596a(false, false);
        }
        boolean z10 = true;
        try {
            this.f1002a = true;
            C0287d m718J = ((C0307x) this.f1005d).m718J(c2770w, c1660z);
            C10833m c10833m = (C10833m) m718J.f935b;
            int m17398i = c10833m.m17398i();
            for (int i8 = 0; i8 < m17398i; i8++) {
                C0305v c0305v = (C0305v) c10833m.m17399j(i8);
                if (!c0305v.m699f() && !c0305v.m702i()) {
                }
                z9 = false;
                break;
            }
            z9 = true;
            int m17398i2 = c10833m.m17398i();
            int i9 = 0;
            while (true) {
                c6491a = (C6491A) this.f1004c;
                if (i9 >= m17398i2) {
                    break;
                }
                C0305v c0305v2 = (C0305v) c10833m.m17399j(i9);
                if (z9 || AbstractC0277H.m597b(c0305v2)) {
                    ((C1351G) this.f1003b).m2883w(c0305v2.m698e(), (C1406s) this.f1006e, AbstractC0277H.m600e(c0305v2.m704k(), 1), true);
                    if (!c1406s.isEmpty()) {
                        c6491a.m11292c(c0305v2.m697d(), c1406s, AbstractC0277H.m597b(c0305v2));
                        c1406s.clear();
                    }
                }
                i9++;
            }
            ((C0292i) c6491a.f26215o).m686d();
            boolean m11300p = c6491a.m11300p(m718J, z8);
            if (!m718J.f934a) {
                int m17398i3 = c10833m.m17398i();
                for (int i10 = 0; i10 < m17398i3; i10++) {
                    C0305v c0305v3 = (C0305v) c10833m.m17399j(i10);
                    if (AbstractC0277H.m608m(c0305v3) && c0305v3.m706m()) {
                        break;
                    }
                }
            }
            z10 = false;
            int m596a = AbstractC0277H.m596a(m11300p, z10);
            this.f1002a = false;
            return m596a;
        } catch (Throwable th) {
            this.f1002a = false;
            throw th;
        }
    }

    /* renamed from: n */
    public void m773n() {
        if (this.f1002a) {
            return;
        }
        ((C10833m) ((C0307x) this.f1005d).f990n).m17391b();
        C6491A c6491a = (C6491A) this.f1004c;
        C5707d c5707d = ((C0292i) c6491a.f26215o).f952a;
        int i8 = c5707d.f22632o;
        if (i8 > 0) {
            Object[] objArr = c5707d.f22630m;
            int i9 = 0;
            do {
                ((C0291h) objArr[i9]).m681f();
                i9++;
            } while (i9 < i8);
        }
        ((C0292i) c6491a.f26215o).f952a.m9507g();
    }

    /* renamed from: p */
    public void m774p(int i8, int i9) {
        if (i8 >= 0.0f) {
            ((C5130d0) this.f1003b).m8390g(i8);
            ((C0666X) this.f1006e).m1536a(i8);
            ((C5130d0) this.f1004c).m8390g(i9);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + i8 + ')').toString());
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: e */
    public void mo765e(long j8) {
    }
}
