package p266e7;

import org.chromium.net.UrlRequest;
import p005A4.C0157e;
import p008B.AbstractC0203L;
import p031D4.C0624m;
import p041E6.C0900B;
import p078J.C1854e0;
import p091K4.EnumC2302W4;
import p100L4.C2880c2;
import p100L4.EnumC2798C;
import p100L4.EnumC2801D;
import p100L4.EnumC2869a;
import p100L4.EnumC2888e2;
import p100L4.EnumC2892f2;
import p100L4.EnumC2893g;
import p100L4.EnumC2896g2;
import p100L4.EnumC2900h2;
import p100L4.EnumC2908j2;
import p100L4.EnumC2912k2;
import p100L4.EnumC2923o;
import p100L4.EnumC2926p;
import p100L4.EnumC2929q;
import p100L4.EnumC2953y;
import p125O4.C3302N;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p300i5.AbstractC8276x5;
import p442z0.AbstractC12295c;

/* renamed from: e7.x */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7057x implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f28394m;

    public /* synthetic */ C7057x(int i8) {
        this.f28394m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f28394m) {
            case 0:
                CharSequence charSequence = (CharSequence) obj;
                AbstractC5444k.m9028h(charSequence, "it");
                return charSequence.toString();
            case 1:
                AbstractC5444k.m9028h((C1854e0) obj, "$this$KeyboardActions");
                return c0900b;
            case 2:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "url");
                C0624m c0624m = C0624m.f2214a;
                if (C0624m.m1477i(str)) {
                    return str;
                }
                return null;
            case 3:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                C0157e.Companion.getClass();
                int hashCode = str2.hashCode();
                return hashCode != -1626635183 ? hashCode != -856957830 ? (hashCode == 107864 && str2.equals("mal")) ? "MyAnimeList" : str2 : !str2.equals("anilist") ? str2 : "AniList" : !str2.equals("opensubtitles") ? str2 : "OpenSubtitles";
            case 4:
                return AbstractC0203L.m511l(((Integer) obj).intValue(), "%");
            case 5:
                C3302N c3302n = (C3302N) obj;
                String str3 = c3302n != null ? c3302n.f11864b : null;
                return str3 == null ? "" : str3;
            case 6:
                C3302N c3302n2 = (C3302N) obj;
                if (c3302n2 != null) {
                    return c3302n2.f11865c;
                }
                return null;
            case 7:
                EnumC2801D enumC2801D = (EnumC2801D) obj;
                AbstractC5444k.m9028h(enumC2801D, "it");
                return enumC2801D.f9898n;
            case 8:
                EnumC2801D enumC2801D2 = (EnumC2801D) obj;
                AbstractC5444k.m9028h(enumC2801D2, "it");
                return enumC2801D2.f9898n;
            case 9:
                EnumC2888e2 enumC2888e2 = (EnumC2888e2) obj;
                AbstractC5444k.m9028h(enumC2888e2, "it");
                return enumC2888e2.f10382n;
            case 10:
                EnumC2888e2 enumC2888e22 = (EnumC2888e2) obj;
                AbstractC5444k.m9028h(enumC2888e22, "it");
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5192u0(enumC2888e22.f10381m);
                return c0900b;
            case 11:
                return AbstractC8276x5.m13820a0(((Float) obj).floatValue());
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                EnumC2929q enumC2929q = (EnumC2929q) obj;
                AbstractC5444k.m9028h(enumC2929q, "it");
                return enumC2929q.f10585n;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                EnumC2926p enumC2926p = (EnumC2926p) obj;
                AbstractC5444k.m9028h(enumC2926p, "it");
                return enumC2926p.f10574n;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                EnumC2923o enumC2923o = (EnumC2923o) obj;
                AbstractC5444k.m9028h(enumC2923o, "it");
                return enumC2923o.f10562n;
            case AbstractC12295c.f51960e /* 15 */:
                EnumC2896g2 enumC2896g2 = (EnumC2896g2) obj;
                AbstractC5444k.m9028h(enumC2896g2, "it");
                return enumC2896g2.f10427n;
            case 16:
                EnumC2896g2 enumC2896g22 = (EnumC2896g2) obj;
                AbstractC5444k.m9028h(enumC2896g22, "it");
                return enumC2896g22.f10428o;
            case 17:
                EnumC2892f2 enumC2892f2 = (EnumC2892f2) obj;
                AbstractC5444k.m9028h(enumC2892f2, "it");
                return enumC2892f2.f10406n;
            case 18:
                EnumC2893g enumC2893g = (EnumC2893g) obj;
                AbstractC5444k.m9028h(enumC2893g, "it");
                return enumC2893g.f10415n;
            case 19:
                EnumC2798C enumC2798C = (EnumC2798C) obj;
                AbstractC5444k.m9028h(enumC2798C, "it");
                return enumC2798C.f9886n;
            case 20:
                EnumC2869a enumC2869a = (EnumC2869a) obj;
                AbstractC5444k.m9028h(enumC2869a, "it");
                return enumC2869a.f10048n;
            case 21:
                EnumC2953y enumC2953y = (EnumC2953y) obj;
                AbstractC5444k.m9028h(enumC2953y, "it");
                return enumC2953y.f10674n;
            case 22:
                EnumC2869a enumC2869a2 = (EnumC2869a) obj;
                AbstractC5444k.m9028h(enumC2869a2, "it");
                return enumC2869a2.f10049o;
            case 23:
                EnumC2908j2 enumC2908j2 = (EnumC2908j2) obj;
                AbstractC5444k.m9028h(enumC2908j2, "it");
                return enumC2908j2.f10484n;
            case 24:
                EnumC2908j2 enumC2908j22 = (EnumC2908j2) obj;
                AbstractC5444k.m9028h(enumC2908j22, "it");
                return enumC2908j22.f10485o;
            case 25:
                EnumC2900h2 enumC2900h2 = (EnumC2900h2) obj;
                AbstractC5444k.m9028h(enumC2900h2, "it");
                return enumC2900h2.f10441n;
            case 26:
                EnumC2900h2 enumC2900h22 = (EnumC2900h2) obj;
                AbstractC5444k.m9028h(enumC2900h22, "it");
                return enumC2900h22.f10442o;
            case 27:
                EnumC2912k2 enumC2912k2 = (EnumC2912k2) obj;
                AbstractC5444k.m9028h(enumC2912k2, "it");
                return enumC2912k2.f10503n;
            case 28:
                EnumC2798C enumC2798C2 = (EnumC2798C) obj;
                AbstractC5444k.m9028h(enumC2798C2, "it");
                return enumC2798C2.f9886n;
            default:
                EnumC2302W4 enumC2302W4 = (EnumC2302W4) obj;
                AbstractC5444k.m9028h(enumC2302W4, "it");
                return enumC2302W4.f8344n;
        }
    }
}
