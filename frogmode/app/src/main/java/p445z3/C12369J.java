package p445z3;

import android.os.Bundle;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p349o.AbstractC10303E;

/* renamed from: z3.J */
/* loaded from: classes.dex */
public final class C12369J extends AbstractC12375P {

    /* renamed from: l */
    public final /* synthetic */ int f52246l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12369J(int i8, boolean z8) {
        super(z8);
        this.f52246l = i8;
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: a */
    public final Object mo19608a(String str, Bundle bundle) {
        switch (this.f52246l) {
            case 0:
                return (Boolean) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
            case 1:
                Object m16466t = AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
                AbstractC5444k.m9026f(m16466t, "null cannot be cast to non-null type kotlin.Float");
                return (Float) m16466t;
            case 2:
                Object m16466t2 = AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
                AbstractC5444k.m9026f(m16466t2, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) m16466t2;
            case 3:
                Object m16466t3 = AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
                AbstractC5444k.m9026f(m16466t3, "null cannot be cast to non-null type kotlin.Long");
                return (Long) m16466t3;
            default:
                return (String) AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: b */
    public final String mo19609b() {
        switch (this.f52246l) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return "long";
            default:
                return "string";
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: d */
    public final Object mo19611d(String str) {
        boolean z8;
        int parseInt;
        String str2;
        long parseLong;
        switch (this.f52246l) {
            case 0:
                if (str.equals("true")) {
                    z8 = true;
                } else {
                    if (!str.equals("false")) {
                        throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                    }
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            case 1:
                return Float.valueOf(Float.parseFloat(str));
            case 2:
                if (AbstractC7056w.m12391I0(str, "0x", false)) {
                    String substring = str.substring(2);
                    AbstractC5444k.m9027g(substring, "substring(...)");
                    AbstractC3487a.m6356w(16);
                    parseInt = Integer.parseInt(substring, 16);
                } else {
                    parseInt = Integer.parseInt(str);
                }
                return Integer.valueOf(parseInt);
            case 3:
                if (AbstractC7056w.m12383A0(str, "L", false)) {
                    str2 = str.substring(0, str.length() - 1);
                    AbstractC5444k.m9027g(str2, "substring(...)");
                } else {
                    str2 = str;
                }
                if (AbstractC7056w.m12391I0(str, "0x", false)) {
                    String substring2 = str2.substring(2);
                    AbstractC5444k.m9027g(substring2, "substring(...)");
                    AbstractC3487a.m6356w(16);
                    parseLong = Long.parseLong(substring2, 16);
                } else {
                    parseLong = Long.parseLong(str2);
                }
                return Long.valueOf(parseLong);
            default:
                if (str.equals("null")) {
                    return null;
                }
                return str;
        }
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: e */
    public final void mo19612e(Bundle bundle, String str, Object obj) {
        switch (this.f52246l) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                AbstractC5444k.m9028h(str, "key");
                bundle.putBoolean(str, booleanValue);
                break;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                AbstractC5444k.m9028h(str, "key");
                bundle.putFloat(str, floatValue);
                break;
            case 2:
                int intValue = ((Number) obj).intValue();
                AbstractC5444k.m9028h(str, "key");
                bundle.putInt(str, intValue);
                break;
            case 3:
                long longValue = ((Number) obj).longValue();
                AbstractC5444k.m9028h(str, "key");
                bundle.putLong(str, longValue);
                break;
            default:
                AbstractC5444k.m9028h(str, "key");
                bundle.putString(str, (String) obj);
                break;
        }
    }
}
