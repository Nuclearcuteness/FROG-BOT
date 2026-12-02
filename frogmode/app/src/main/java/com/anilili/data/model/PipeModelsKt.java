package com.anilili.data.model;

import java.util.List;
import p041E6.C0911j;
import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p437y4.C12263z1;

/* loaded from: classes3.dex */
public final class PipeModelsKt {
    public static final List<C0911j> aniSkipSegmentIds(SkipTimes skipTimes) {
        AbstractC5444k.m9028h(skipTimes, "<this>");
        String introSkipId = skipTimes.getIntroSkipId();
        C0911j c0911j = introSkipId != null ? new C0911j(introSkipId, "Intro") : null;
        String outroSkipId = skipTimes.getOutroSkipId();
        C0911j c0911j2 = outroSkipId != null ? new C0911j(outroSkipId, "Outro") : null;
        String recapSkipId = skipTimes.getRecapSkipId();
        return AbstractC1145n.m2276j0(new C0911j[]{c0911j, c0911j2, recapSkipId != null ? new C0911j(recapSkipId, "Recap") : null});
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean hasUsableWindow(SkipTimes skipTimes) {
        boolean z8;
        Double outroStart;
        boolean z9;
        Double recapStart;
        boolean z10;
        Boolean bool;
        AbstractC5444k.m9028h(skipTimes, "<this>");
        Double introEnd = skipTimes.getIntroEnd();
        if (introEnd != null) {
            double doubleValue = introEnd.doubleValue();
            Double introStart = skipTimes.getIntroStart();
            if (doubleValue > (introStart != null ? introStart.doubleValue() : 0.0d)) {
                z8 = true;
                outroStart = skipTimes.getOutroStart();
                Boolean bool2 = null;
                if (outroStart == null) {
                    double doubleValue2 = outroStart.doubleValue();
                    Double outroEnd = skipTimes.getOutroEnd();
                    if (outroEnd != null) {
                        bool = Boolean.valueOf(outroEnd.doubleValue() > doubleValue2);
                    } else {
                        bool = null;
                    }
                    z9 = AbstractC5444k.m9023c(bool, Boolean.TRUE);
                } else {
                    z9 = false;
                }
                recapStart = skipTimes.getRecapStart();
                if (recapStart == null) {
                    double doubleValue3 = recapStart.doubleValue();
                    Double recapEnd = skipTimes.getRecapEnd();
                    if (recapEnd != null) {
                        bool2 = Boolean.valueOf(recapEnd.doubleValue() > doubleValue3);
                    }
                    z10 = AbstractC5444k.m9023c(bool2, Boolean.TRUE);
                } else {
                    z10 = false;
                }
                return !z8 || z9 || z10;
            }
        }
        z8 = false;
        outroStart = skipTimes.getOutroStart();
        Boolean bool22 = null;
        if (outroStart == null) {
        }
        recapStart = skipTimes.getRecapStart();
        if (recapStart == null) {
        }
        if (z8) {
        }
    }

    public static final boolean playsInWebView(StreamItem streamItem, String str) {
        AbstractC5444k.m9028h(streamItem, "<this>");
        AbstractC5444k.m9028h(str, "provider");
        if (streamItem.isEmbed()) {
            return true;
        }
        C12263z1 c12263z1 = C12263z1.f51811a;
        return C12263z1.f51812b.contains(str) && streamItem.getFrogInput$app_mobileRelease() == null;
    }
}
