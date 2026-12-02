package p068H7;

import android.content.Context;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p001A0.C0020b;
import p005A4.AbstractC0165m;
import p009B0.C0309z;
import p034D7.C0643d;
import p041E6.C0911j;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p068H7.C1497g;
import p078J.C1808H;
import p150R4.C3829T;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p216Z1.InterfaceC5786a;
import p236b2.C6329o;
import p236b2.C6330p;
import p236b2.C6332r;
import p236b2.InterfaceC6331q;
import p247c4.C6505n;
import p281g4.C7485b;
import p281g4.C7494k;
import p299i4.EnumC7787j;
import p349o.AbstractC10303E;
import p350o0.C10334d;
import p363p4.C10613a;
import p380r4.C10775b;
import p412v4.AbstractC11537c;
import p412v4.C11542h;
import p412v4.C11544j;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12474H;
import p449z7.C12472F;
import p449z7.C12487h;
import p449z7.C12503x;
import p449z7.C12505z;

/* renamed from: H7.g */
/* loaded from: classes.dex */
public final class C1497g {

    /* renamed from: a */
    public final /* synthetic */ int f5253a;

    /* renamed from: b */
    public final Object f5254b;

    /* renamed from: c */
    public Object f5255c;

    /* renamed from: d */
    public Object f5256d;

    /* renamed from: e */
    public Object f5257e;

    /* renamed from: f */
    public Object f5258f;

    /* renamed from: g */
    public Object f5259g;

    public C1497g(C0020b c0020b) {
        this.f5253a = 1;
        C10334d c10334d = C10334d.f44134e;
        this.f5254b = c0020b;
        this.f5255c = c10334d;
        this.f5256d = null;
        this.f5257e = null;
        this.f5258f = null;
        this.f5259g = null;
    }

    /* renamed from: a */
    public static C6332r m3215a(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i8 = 0; i8 < readInt; i8++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0) {
                throw new IOException(AbstractC10303E.m16467u(readInt2, "Invalid value size: "));
            }
            int min = Math.min(readInt2, 10485760);
            byte[] bArr = AbstractC5617G.f22446b;
            int i9 = 0;
            while (i9 != readInt2) {
                int i10 = i9 + min;
                bArr = Arrays.copyOf(bArr, i10);
                dataInputStream.readFully(bArr, i9, min);
                min = Math.min(readInt2 - i10, 10485760);
                i9 = i10;
            }
            hashMap.put(readUTF, bArr);
        }
        return new C6332r(hashMap);
    }

    /* renamed from: b */
    public static void m3216b(C6332r c6332r, DataOutputStream dataOutputStream) {
        Set<Map.Entry> m10912b = c6332r.m10912b();
        dataOutputStream.writeInt(m10912b.size());
        for (Map.Entry entry : m10912b) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    /* renamed from: c */
    public static void m3217c(int i8, Menu menu) {
        menu.add(0, AbstractC0165m.m405q(i8), AbstractC0165m.m406r(i8), AbstractC0165m.m407s(i8)).setShowAsAction(1);
    }

    /* renamed from: d */
    public static void m3218d(Menu menu, int i8, InterfaceC5040a interfaceC5040a) {
        if (interfaceC5040a != null && menu.findItem(AbstractC0165m.m405q(i8)) == null) {
            m3217c(i8, menu);
        } else {
            if (interfaceC5040a != null || menu.findItem(AbstractC0165m.m405q(i8)) == null) {
                return;
            }
            menu.removeItem(AbstractC0165m.m405q(i8));
        }
    }

    /* renamed from: e */
    public C7494k m3219e() {
        C10775b c10775b = (C10775b) this.f5255c;
        C0916o c0916o = (C0916o) this.f5256d;
        if (c0916o == null) {
            final int i8 = 0;
            c0916o = AbstractC12295c.m19507B(new InterfaceC5040a(this) { // from class: g4.d

                /* renamed from: n */
                public final /* synthetic */ C1497g f30886n;

                {
                    this.f30886n = this;
                }

                @Override // p186V6.InterfaceC5040a
                /* renamed from: a */
                public final Object mo15a() {
                    switch (i8) {
                        case 0:
                            return new C10613a((Context) this.f30886n.f5254b).m17133a();
                        default:
                            return C11544j.f49138a.m18819c((Context) this.f30886n.f5254b);
                    }
                }
            });
        }
        C0916o c0916o2 = c0916o;
        C0916o c0916o3 = (C0916o) this.f5257e;
        if (c0916o3 == null) {
            final int i9 = 1;
            c0916o3 = AbstractC12295c.m19507B(new InterfaceC5040a(this) { // from class: g4.d

                /* renamed from: n */
                public final /* synthetic */ C1497g f30886n;

                {
                    this.f30886n = this;
                }

                @Override // p186V6.InterfaceC5040a
                /* renamed from: a */
                public final Object mo15a() {
                    switch (i9) {
                        case 0:
                            return new C10613a((Context) this.f30886n.f5254b).m17133a();
                        default:
                            return C11544j.f49138a.m18819c((Context) this.f30886n.f5254b);
                    }
                }
            });
        }
        C0916o c0916o4 = c0916o3;
        C0916o c0916o5 = (C0916o) this.f5258f;
        if (c0916o5 == null) {
            c0916o5 = AbstractC12295c.m19507B(new C3829T(6));
        }
        C0916o c0916o6 = c0916o5;
        C1157z c1157z = C1157z.f3959m;
        return new C7494k((Context) this.f5254b, c10775b, c0916o2, c0916o4, c0916o6, new C7485b(c1157z, c1157z, c1157z, c1157z, c1157z), (C11542h) this.f5259g);
    }

    /* renamed from: f */
    public C12487h m3220f() {
        C12487h c12487h = (C12487h) this.f5259g;
        if (c12487h != null) {
            return c12487h;
        }
        C12487h c12487h2 = C12487h.f52655n;
        C12487h m19731k = AbstractC12474H.m19731k((C12503x) this.f5255c);
        this.f5259g = m19731k;
        return m19731k;
    }

    /* renamed from: g */
    public C6329o m3221g(String str) {
        return (C6329o) ((HashMap) this.f5254b).get(str);
    }

    /* renamed from: h */
    public C6329o m3222h(String str) {
        HashMap hashMap = (HashMap) this.f5254b;
        C6329o c6329o = (C6329o) hashMap.get(str);
        if (c6329o != null) {
            return c6329o;
        }
        SparseArray sparseArray = (SparseArray) this.f5255c;
        int size = sparseArray.size();
        int i8 = 0;
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt < 0) {
            while (i8 < size && i8 == sparseArray.keyAt(i8)) {
                i8++;
            }
            keyAt = i8;
        }
        C6329o c6329o2 = new C6329o(keyAt, str);
        hashMap.put(str, c6329o2);
        sparseArray.put(keyAt, str);
        ((SparseBooleanArray) this.f5257e).put(keyAt, true);
        ((InterfaceC6331q) this.f5258f).mo761a(c6329o2);
        return c6329o2;
    }

    /* renamed from: i */
    public void m3223i(long j8) {
        InterfaceC6331q interfaceC6331q;
        InterfaceC6331q interfaceC6331q2 = (InterfaceC6331q) this.f5258f;
        interfaceC6331q2.mo765e(j8);
        InterfaceC6331q interfaceC6331q3 = (InterfaceC6331q) this.f5259g;
        if (interfaceC6331q3 != null) {
            interfaceC6331q3.mo765e(j8);
        }
        boolean mo762b = interfaceC6331q2.mo762b();
        SparseArray sparseArray = (SparseArray) this.f5255c;
        HashMap hashMap = (HashMap) this.f5254b;
        if (mo762b || (interfaceC6331q = (InterfaceC6331q) this.f5259g) == null || !interfaceC6331q.mo762b()) {
            interfaceC6331q2.mo767g(hashMap, sparseArray);
        } else {
            ((InterfaceC6331q) this.f5259g).mo767g(hashMap, sparseArray);
            interfaceC6331q2.mo764d(hashMap);
        }
        InterfaceC6331q interfaceC6331q4 = (InterfaceC6331q) this.f5259g;
        if (interfaceC6331q4 != null) {
            interfaceC6331q4.mo768h();
            this.f5259g = null;
        }
    }

    /* renamed from: j */
    public void m3224j(String str) {
        HashMap hashMap = (HashMap) this.f5254b;
        C6329o c6329o = (C6329o) hashMap.get(str);
        if (c6329o != null && c6329o.m10901g() && c6329o.m10903i()) {
            hashMap.remove(str);
            SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f5257e;
            int i8 = c6329o.f25564a;
            boolean z8 = sparseBooleanArray.get(i8);
            ((InterfaceC6331q) this.f5258f).mo766f(c6329o, z8);
            SparseArray sparseArray = (SparseArray) this.f5255c;
            if (z8) {
                sparseArray.remove(i8);
                sparseBooleanArray.delete(i8);
            } else {
                sparseArray.put(i8, null);
                ((SparseBooleanArray) this.f5256d).put(i8, true);
            }
        }
    }

    /* renamed from: k */
    public C12472F m3225k() {
        C12472F c12472f = new C12472F();
        c12472f.f52583e = new LinkedHashMap();
        c12472f.f52579a = (C12505z) this.f5254b;
        c12472f.f52580b = (String) this.f5256d;
        c12472f.f52582d = (AbstractC12474H) this.f5257e;
        Map map = (Map) this.f5258f;
        c12472f.f52583e = map.isEmpty() ? new LinkedHashMap() : AbstractC1125G.m2235n0(map);
        c12472f.f52581c = ((C12503x) this.f5255c).m19770j();
        return c12472f;
    }

    /* renamed from: l */
    public boolean m3226l(ActionMode actionMode, MenuItem menuItem) {
        AbstractC5444k.m9025e(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == AbstractC0165m.m405q(1)) {
            C1808H c1808h = (C1808H) this.f5256d;
            if (c1808h != null) {
                c1808h.mo15a();
            }
        } else if (itemId == AbstractC0165m.m405q(2)) {
            C1808H c1808h2 = (C1808H) this.f5257e;
            if (c1808h2 != null) {
                c1808h2.mo15a();
            }
        } else if (itemId == AbstractC0165m.m405q(3)) {
            C1808H c1808h3 = (C1808H) this.f5258f;
            if (c1808h3 != null) {
                c1808h3.mo15a();
            }
        } else {
            if (itemId != AbstractC0165m.m405q(4)) {
                return false;
            }
            C1808H c1808h4 = (C1808H) this.f5259g;
            if (c1808h4 != null) {
                c1808h4.mo15a();
            }
        }
        if (actionMode != null) {
            actionMode.finish();
        }
        return true;
    }

    /* renamed from: m */
    public void m3227m(ActionMode actionMode, Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null menu");
        }
        if (actionMode == null) {
            throw new IllegalArgumentException("onCreateActionMode requires a non-null mode");
        }
        if (((C1808H) this.f5256d) != null) {
            m3217c(1, menu);
        }
        if (((C1808H) this.f5257e) != null) {
            m3217c(2, menu);
        }
        if (((C1808H) this.f5258f) != null) {
            m3217c(3, menu);
        }
        if (((C1808H) this.f5259g) != null) {
            m3217c(4, menu);
        }
    }

    /* renamed from: n */
    public boolean m3228n(ActionMode actionMode, Menu menu) {
        if (actionMode == null || menu == null) {
            return false;
        }
        m3218d(menu, 1, (C1808H) this.f5256d);
        m3218d(menu, 2, (C1808H) this.f5257e);
        m3218d(menu, 3, (C1808H) this.f5258f);
        m3218d(menu, 4, (C1808H) this.f5259g);
        return true;
    }

    /* renamed from: o */
    public void m3229o() {
        ((InterfaceC6331q) this.f5258f).mo763c((HashMap) this.f5254b);
        SparseBooleanArray sparseBooleanArray = (SparseBooleanArray) this.f5256d;
        int size = sparseBooleanArray.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((SparseArray) this.f5255c).remove(sparseBooleanArray.keyAt(i8));
        }
        sparseBooleanArray.clear();
        ((SparseBooleanArray) this.f5257e).clear();
    }

    public String toString() {
        switch (this.f5253a) {
            case 4:
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.f5256d);
                sb.append(", url=");
                sb.append((C12505z) this.f5254b);
                C12503x c12503x = (C12503x) this.f5255c;
                if (c12503x.size() != 0) {
                    sb.append(", headers=[");
                    int i8 = 0;
                    for (Object obj : c12503x) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        C0911j c0911j = (C0911j) obj;
                        String str = (String) c0911j.f3268m;
                        String str2 = (String) c0911j.f3269n;
                        if (i8 > 0) {
                            sb.append(", ");
                        }
                        sb.append(str);
                        sb.append(':');
                        sb.append(str2);
                        i8 = i9;
                    }
                    sb.append(']');
                }
                Map map = (Map) this.f5258f;
                if (!map.isEmpty()) {
                    sb.append(", tags=");
                    sb.append(map);
                }
                sb.append('}');
                String sb2 = sb.toString();
                AbstractC5444k.m9027g(sb2, "StringBuilder().apply(builderAction).toString()");
                return sb2;
            default:
                return super.toString();
        }
    }

    public C1497g(C12505z c12505z, String str, C12503x c12503x, AbstractC12474H abstractC12474H, Map map) {
        this.f5253a = 4;
        AbstractC5444k.m9028h(c12505z, "url");
        AbstractC5444k.m9028h(str, "method");
        this.f5254b = c12505z;
        this.f5256d = str;
        this.f5255c = c12503x;
        this.f5257e = abstractC12474H;
        this.f5258f = map;
    }

    public C1497g(Context context) {
        this.f5253a = 3;
        this.f5254b = context.getApplicationContext();
        this.f5255c = AbstractC11537c.f49122a;
        this.f5256d = null;
        this.f5257e = null;
        this.f5258f = null;
        this.f5259g = new C11542h(true, true, true, 4, EnumC7787j.f31911m);
    }

    public C1497g(InterfaceC5786a interfaceC5786a, File file) {
        this.f5253a = 2;
        this.f5254b = new HashMap();
        this.f5255c = new SparseArray();
        this.f5256d = new SparseBooleanArray();
        this.f5257e = new SparseBooleanArray();
        C6330p c6330p = interfaceC5786a != null ? new C6330p(interfaceC5786a) : null;
        File file2 = new File(file, "cached_content_index.exi");
        C0309z c0309z = new C0309z();
        c0309z.f1003b = null;
        c0309z.f1004c = null;
        c0309z.f1005d = new C6505n(file2);
        if (c6330p != null) {
            this.f5258f = c6330p;
            this.f5259g = c0309z;
        } else {
            String str = AbstractC5617G.f22445a;
            this.f5258f = c0309z;
            this.f5259g = c6330p;
        }
    }

    public C1497g(C0643d c0643d) {
        this.f5253a = 0;
        AbstractC5444k.m9028h(c0643d, "taskRunner");
        this.f5254b = c0643d;
        this.f5259g = AbstractC1499i.f5260a;
    }
}
