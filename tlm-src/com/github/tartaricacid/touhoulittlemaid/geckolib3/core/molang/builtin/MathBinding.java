/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.binding.ContextBinding;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.ACos;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.ASin;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.ATan2;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Abs;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Atan;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Ceil;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Clamp;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Cos;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.DieRoll;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.DieRollInteger;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Exp;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Floor;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.HermitBlend;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Lerp;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.LerpRotate;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Ln;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Max;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Min;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.MinAngle;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Mod;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Pow;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Random;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.RandomInteger;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Round;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Sin;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Sqrt;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math.Trunc;

public class MathBinding
extends ContextBinding {
    public static final MathBinding INSTANCE = new MathBinding();

    private MathBinding() {
        this.constValue("pi", Math.PI);
        this.constValue("e", Math.E);
        this.function("floor", new Floor());
        this.function("round", new Round());
        this.function("ceil", new Ceil());
        this.function("trunc", new Trunc());
        this.function("clamp", new Clamp());
        this.function("max", new Max());
        this.function("min", new Min());
        this.function("abs", new Abs());
        this.function("exp", new Exp());
        this.function("ln", new Ln());
        this.function("sqrt", new Sqrt());
        this.function("mod", new Mod());
        this.function("pow", new Pow());
        this.function("sin", new Sin());
        this.function("cos", new Cos());
        this.function("acos", new ACos());
        this.function("asin", new ASin());
        this.function("atan", new Atan());
        this.function("atan2", new ATan2());
        this.function("lerp", new Lerp());
        this.function("lerprotate", new LerpRotate());
        this.function("random", new Random());
        this.function("random_integer", new RandomInteger());
        this.function("die_roll", new DieRoll());
        this.function("die_roll_integer", new DieRollInteger());
        this.function("hermite_blend", new HermitBlend());
        this.function("min_angle", new MinAngle());
        this.function("randomi", new RandomInteger());
        this.function("roll", new DieRoll());
        this.function("rolli", new DieRollInteger());
        this.function("hermite", new HermitBlend());
    }
}

