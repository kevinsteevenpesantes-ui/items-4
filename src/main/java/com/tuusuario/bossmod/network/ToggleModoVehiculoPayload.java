package com.tuusuario.bossmod.network;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ToggleModoVehiculoPayload(boolean alternarModo, boolean subir, boolean bajar) implements CustomPayload {
    public static final Id<ToggleModoVehiculoPayload> ID =
            new Id<>(Identifier.of("bossmod", "control_vehiculo"));

    public static final PacketCodec<RegistryByteBuf, ToggleModoVehiculoPayload> CODEC =
            PacketCodec.tuple(
                    PacketCodecs.BOOL, ToggleModoVehiculoPayload::alternarModo,
                    PacketCodecs.BOOL, ToggleModoVehiculoPayload::subir,
                    PacketCodecs.BOOL, ToggleModoVehiculoPayload::bajar,
                    ToggleModoVehiculoPayload::new
            );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
