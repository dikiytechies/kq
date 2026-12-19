package com.dikiytechies.ripples_kq.network.toClient;

import com.dikiytechies.ripples_kq.AddonPackets;
import com.dikiytechies.ripples_kq.jojo_impl.stands.ability.DetonateBombAbility.BombExplosion;
import com.github.standobyte.jojo.customobjects.explosion.CustomExplosion;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record StandSilentExplosionPacket(BombExplosion explosion, Vec3 center) implements CustomPacketPayload {
	private static CustomPacketPayload.Type<StandSilentExplosionPacket> type;

	public static class Handler implements AddonPackets.PacketOGHandler<StandSilentExplosionPacket> {
		
		public Handler(ResourceLocation packetId) {
			type = new CustomPacketPayload.Type<StandSilentExplosionPacket>(packetId);
		}

		@Override
		public void handle(StandSilentExplosionPacket payload, IPayloadContext context) {
			if (payload.explosion() != null) {
				payload.explosion().finalizeSilent();
			}
		}


		@Override
		public void encode(StandSilentExplosionPacket packet, RegistryFriendlyByteBuf buf) {
			Vec3 center = packet.center();
			
			buf.writeVec3(center);
			packet.explosion().encode(buf, center.x, center.y, center.z);
		}

		@Override
		public StandSilentExplosionPacket decode(RegistryFriendlyByteBuf buf) {
			Vec3 center = buf.readVec3();
			return new StandSilentExplosionPacket((BombExplosion) CustomExplosion.decode(buf, center.x, center.y, center.z), center);
		}
		
		@Override
		public Type<StandSilentExplosionPacket> type() {
			return type;
		}
	}
	
	@Override
	public Type<? extends CustomPacketPayload> type() {
		return type;
	}
}
