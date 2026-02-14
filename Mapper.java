 package wentra.utils.mapper;
    public class Mapper { 
    public static Class<?> EntityClass;
    public static Class<?> InventoryPlayer;
    public static Class<?> IBlockState;
    public static Class<?> EntityLivingBase;
    public static Class<?> PlayerControllerMP;
    public static Class<?> EntityPlayer;
    public static Class<?> EntityPlayerSP;
    public static Class<?> AbstractClientPlayer;
    public static Class<?> NetworkPlayerInfo;
    public static Class<?> World;
    public static Class<?> MotionContainer;
    public static Class<?> Minecraft;
    public static Class<?> GameSettings;
    public static Class<?> KeyBinding;
    public static Class<?> Config;
    public static Class<?> BooleanContainer;
    public static Class<?> Block;
    public static Class<?> IInventory;
    public static Class<?> FloatContainer;
    public static Class<?> RenderManager;
    public static Class<?> EffectRenderer;
    public static Class<?> TextureManager;
    public static Class<?> ItemBlock;
    public static Class<?> Item;
    public static Class<?> GuiChest;
    public static Class<?> Slot;
    public static Class<?> AbstractTexture;
    public static Class<?> FontRenderer;
    public static Class<?> DynamicTexture;
    public static Class<?> ScaledResolution;
    public static Class<?> ResourceLocation;
    public static Class<?> GuiScreen;
    public static Class<?> Gui;
    public static Class<?> GuiIngame;
    public static Class<?> Container;
    public static Class<?> GuiContainer;
    public static Class<?> NetworkManager;
    public static Class<?> NetHandlerPlayClient;
    public static Class<?> NetworkHandler;
    public static Class<?> C0APacketAnimation;
    public static Class<?> S18PacketEntityTeleport;
    public static Class<?> C02PacketUseEntityAction;
    public static Class<?> C02PacketUseEntity;
    public static Class<?> S12PacketEntityVelocity;
    public static Class<?> PacketClass;
    public static Class<?> IChatComponent;
    public static Class<?> ChatComponentText;
    public static Class<?> ChatComponentStyle;
    public static Class<?> ItemStack;
    public static Class<?> BlockPos;
    public static Class<?> EnumFacing;
    public static Class<?> Vec3;
    public static Class<?> Tessellator;
    public static Class<?> WorldRenderer;
    public static Class<?> Chunk;
    public static Method setPositionAndRotation;
    public static Method isAirBlock;
    public static Method getBlock;
    public static Method getSlot;
    public static Method getValueMotion;
    public static Method setPositionAndUpdate;
    public static Method setLocationAndAngles;
    public static Method getLocationSkin;
    public static Method getLocationCape;
    public static Method getDistanceToEntity;
    public static Method getDistanceToCamera;
    public static Method getEntityHealth;
    public static Method getEyeHeight;
    public static Method getFlag;
    public static Method getHeldItem;
    public static Method getValueFloat;
    public static Method getValueBoolean;
    public static Method setRenderPosition;
    public static Method renderParticles;
    public static Method renderWitherSkull;
    public static Method renderGameOverlay;
    public static Method getTextureManager;
    public static Method getGlTextureId;
    public static Method getStack;
    public static Method drawScaledCustomSizeModalRect;
    public static Method drawModalRectWithCustomSizedTexture;
    public static Method bindTexture;
    public static Method drawRect;
    public static Method displayGuiScreen;
    public static Method mouseClicked;
    public static Method keyTyped;
    public static Method drawScreen;
    public static Method mouseReleased;
    public static Method setKeyBindState;
    public static Method isKeyDown;
    public static Method KeyBinding_onTick;
    public static Method scaleFactorMethod;
    public static Method heightMethod;
    public static Method widthMethod;
    public static Method getThePlayer;
    public static Method sendPacket;
    public static Method addChatMessage;
    public static Method getStringWidth;
    public static Method windowClick;
    private static Class<?> c_World = null;
    public static Method onPlayerRightClick;
    public static Method rena_getStepHeight;
    public static Method rena_setStepHeight;
    public static Method getIdFromBlock;
    public static Method getBlockState;
    public static Method tessellatorInstance;
    public static Method tessellatorGetWorldRenderer;
    public static Method worldRendererPos;
    public static Method worldRendererColor;
    public static Method getTheWorld;
    public static Method getMinecraft;
    public static Method getBlockFromState;
    public static Method getSendQueue;
    public static Method addToSendQueue;
    public static Method getBlockFromChunk;
    public static Method getChunkFromChunkCoords;
    public static Method isSingleplayer;
    public static Method getBlockReachDistance;
    public static Method getDistanceXZ;
    public static Field keyBindForward;
    public static Field playerController;
    public static Field keyBindLeft;
    public static Field keyBindBack;
    public static Field keyBindRight;
    public static Field keyBindJump;
    public static Field keyBindSneak;
    public static Field keyBindSprint;
    public static Field KeyBindPressed;
    public static Field moveStrafing;
    public static Field moveForward;
    public static Field isInWeb;
    public static Field onGround;
    public static Field locationSkin;
    public static Field locationCape;
    public static Field CRlocationCape;
    public static Field playerInfo;
    public static Field isSwingInProgress;
    public static Field fallDistance;
    public static Field motionX;
    public static Field motionY;
    public static Field motionZ;
    public static Field posX;
    public static Field posY;
    public static Field posZ;
    public static Field prevPosX;
    public static Field prevPosY;
    public static Field prevPosZ;
    public static Field lastTickPosX;
    public static Field lastTickPosY;
    public static Field lastTickPosZ;
    public static Field rotationYaw;
    public static Field rotationPitch;
    public static Field prevRotationYaw;
    public static Field windowId;
    public static Field Container_inventorySlots;
    public static Field prevRotationPitch;
    public static Field viewerPosX;
    public static Field viewerPosY;
    public static Field viewerPosZ;
    public static Field renderPosX;
    public static Field renderPosY;
    public static Field renderPosZ;
    public static Field renderManagerF;
    public static Field renderManager;
    public static Field fontRendererObj;
    public static Field theMinecraft;
    public static Field gameSettings;
    public static Field renderEngine;
    public static Field currentScreen;
    public static Field inventorySlots;
    public static Field partialTicks;
    public static Field thirdPersonView;
    public static Field ticksExisted;
    public static Field worldObj;
    public static Field sendQueue;
    public static Field playerEntitiesList;
    public static Field channel;
    public static Field stepHeight;
    public static Field blockReachDistanceField;
    public static Field playerConnection;
    public static Field hurtTimeField;
    public static Class<?> RenderPlayer;
    public static Class<?> LayerRenderer;
    public static Method getRenderManager;
    public static Field skinMap;
    public static Method getSkinMap;
    public static Field entityRenderMap;
    public static Method getEntityRenderMap;
    public static Field layerRenderers;
    public static Class<?> BlockBed;
    public static Class<?> WorldClient;
    public static Class<?> BlockAir;
    public static Class<?> CPacketPlayerDigging;
    public static Class<?> BlockPosClass;
    public static Class<?> EnumFacingClass;
    public static Class<?> CPacketPlayerDiggingActionEnum;
    public static Field positionField;
    public static Field facingField;
    public static Field statusField;
    private static Class<?> c_Block = null;
    private static Class<?> c_Chunk = null;
    private static Class<?> c_BlockPos = null;
    private static Class<?> c_IBlockState = null;
    private static Method m_getChunk = null;
    private static Method m_world_getBlockState = null;
    private static Method m_getBlock = null;
    private static Method m_state_getBlock = null;
    private static Method m_getIdFromBlock = null;
    private static Constructor<?> ctor_BlockPos = null;
    public static Field playerViewX;
    public static Field playerViewY;
    public static Class<?> CR_IconEnum;
    public static Method CR_getWidth;
    public static Method CR_getHeight;
    public static Method CR_getDisplayName;
    public static Method CR_getModel;
    public static Method CR_getTexture;
    public static Class<?> IMob;
    public static Field IMob_mobSelector;
    public static Field IMob_VISIBLE_MOB_SELECTOR;
    public static Method getLoadedEntityList;
    public static Class<?> CPacketPlayer;
    public static Field xField;
    public static Field yField;
    public static Field zField;
    public static Field yawField;
    public static Field pitchField;
    public static Field onGroundField;
    public static Field movingField;
    public static Field rotatingField;
    public static Constructor<?> ctorEmpty;
    public static Constructor<?> ctorOnGround;
    public static Constructor<?> ctorC04;
    public static Constructor<?> ctorC05;
    public static Constructor<?> ctorC06;
    public static Class<?> INetHandlerPlayServer;
    public static Class<?> C04PacketPlayerPosition;
    public static Class<?> C05PacketPlayerLook;
    public static Class<?> C06PacketPlayerPosLook;
    public static Class<?> chatMessageClass;
    public static Constructor<?> chatMessageConstructor;
    public static Method getMessageMethod;
    public static Class<?> ModelRenderer;
    public static Field mr_boxName;
    public static Field mr_showModel;
    public static Field mr_isHidden;
    public static Field mr_mirror;
    public static Field mr_mirrorV;
    public static Field mr_textureWidth;
    public static Field mr_textureHeight;
    public static List<Field> mr_floatFields = new ArrayList<>();
    public static Method mr_render;
    public static Method mr_renderWithRotation;
    public static Method mr_postRender;
    public static Method mr_setRotationPoint;
    public static Method mr_setTextureOffset;
    public static Method mr_setTextureSize;
    public static Method mr_addChild;
    public static Method mr_addBox_1;
    public static Method mr_addBox_2;
    public static Method mr_addBox_3;
    public static Method mr_compileDisplayList;
    public static List<Object> CR_constants = new ArrayList();
    public static Class<?> CPacketChatMessage;
    public static Field CPacketChatMessage_message;
    public static Constructor<?> CPacketChatMessage_ctor_String;
    public static Method CPacketChatMessage_readPacketData;
    public static Method CPacketChatMessage_writePacketData;
    public static Method CPacketChatMessage_processPacket;
    public static Method CPacketChatMessage_getMessage;
    public static Class<?> SPacketJoinGame;
    public static Class<?> GameTypeCls;
    public static Class<?> EnumDifficultyCls;
    public static Class<?> WorldTypeCls;
    public static Class<?> SPacketCustomPayload;
    public static Class<?> CPacketCustomPayload;
    public static Method SPacketCustomPayload_getChannelName;
    public static Method SPacketCustomPayload_getBufferData;
    public static Method CPacketCustomPayload_ctor_String_PacketBuffer;
    public static Method CPacketCustomPayload_getChannelName;
    public static Method CPacketCustomPayload_getBufferData;
    public static Method SPJG_readPacketData;
    public static Method SPJG_writePacketData;
    public static Method SPJG_processPacket;
    public static Class<?> entityAgeableClass;
    public static Class<?> RayTraceResult;
    public static Field entityHitField;
    public static Method rayTrace;
    public static Field renderArmYaw;
    public static Field renderArmPitch;
    public static Field prevRenderArmYaw;
    public static Field prevRenderArmPitch;
    public static Class<?> EntityAnimal;
    public static Field spawnableBlockField;
    public static Method isBreedingItemMethod;
    public static Method canMateWithMethod;
    public static Method resetInLoveMethod;
    public static Method isInLoveMethod;
    public static Method setInLoveMethod;
    public static Method getPlayerInLoveMethod;
    public static Field inLoveField;
    public static Field playerInLoveField;
    public static Class<?> EntityMobClass;
    public static Class<?> IMobClass;
    public static Class<?> EntityCreatureClass;
    public static Field Minecraft_attackDelayField;
    public static Field effectRendererInstance;
    private static final String LOG_PATH = "C:\\RenaProducts\\javalog.txt";
    private static final String ERR_PATH = "C:\\RenaProducts\\errors.txt";
    private static final StringBuilder logBuffer = new StringBuilder();
    public static Class<?> S08PacketPlayerPosLook;
    public static Class<?> S08FlagsEnum;
    public static Constructor<?> S08_CTOR_NOARG;
    public static Constructor<?> S08_CTOR_BOOL;
    public static Constructor<?> S08_CTOR_SET;
    public static Method S08_getX;
    public static Method S08_getY;
    public static Method S08_getZ;
    public static Method S08_getYaw;
    public static Method S08_getPitch;
    public static Method S08_isOnGround;
    public static Class<?> C03PacketPlayer;
    public static Constructor<?> C05_CTOR;
    public static Constructor<?> C06_CTOR;
    public static Class<?> PacketBufferClass;
    public static Field forwardKey;
    public static Class<?> C00PacketKeepAlive;
    public static Constructor<?> C00_CTOR_NOARG;
    public static Constructor<?> C00_CTOR_INT;
    public static Field C00_idField;
    public static Class<?> C0BPacketEntityAction;
    public static Constructor<?> C0B_ctor;
    public static Field C0B_actionField;
    public static Enum<?> EnumPlayerAction_JUMP;
    public static Constructor<?> BlockPos_CTOR_III;
    public static Constructor<?> BlockPos_CTOR_DDD;
    public static Method BlockPos_add_III;
    public static Method BlockPos_add_DDD;
    public static Method BlockPos_offset_Facing_I;
    public static Method BlockPos_toLong;
    public static Method BlockPos_fromLong;
    public static Field BlockPos_fieldX;
    public static Field BlockPos_fieldY;
    public static Field BlockPos_fieldZ;
    public static Class<?> CPacketEntityAction_Action;
    public static Field ACTION_START_SNEAKING;
    public static Field ACTION_STOP_SNEAKING;
    public static Field ACTION_STOP_SLEEPING;
    public static Field ACTION_START_SPRINTING;
    public static Field ACTION_STOP_SPRINTING;
    public static Field ACTION_START_RIDING_JUMP;
    public static Field ACTION_STOP_RIDING_JUMP;
    public static Field ACTION_OPEN_INVENTORY;
    public static Class<?> EntityActionEnumClass;
    public static Class<?> ItemStackClassmanuel;
    public static Class<?> ItemClassmanuel;
    public static Class<?> InventoryPlayerClassmanuel;
    public static Class<?> IInventoryClassmanuel;
    public static Class<?> SlotClassmanuel;
    public static Class<?> ContainerClassmanuel;
    public static Class<?> PlayerControllerMPClassmanuel;
    public static Class<?> NetHandlerPlayClientClassmanuel;
    public static Class<?> C07PacketPlayerDiggingClassmanuel;
    public static Class<?> DiggingActionEnumClassmanuel;
    public static Class<?> BlockPosClassmanuel;
    public static Class<?> EnumFacingClassmanuel;
    public static Class<?> EntityVillager;
    public static Class<?> ModelBase;
    public static Field inventoryField;
    public static Field inventoryContainerFieldmanuel;
    public static Field mainInventoryFieldmanuel;
    public static Field armorInventoryFieldmanuel;
    public static Field inventoryContainerField;
    public static Object dropActionEnum;
    public static Object downFacing;
    public static Object zeroBlockPos;
    public static Class<?> MinecraftClassmanuel;
    public static Method getThePlayerManuel;
    public static Method getRenderManagerManuel;
    public static Field theMinecraftFieldManuel;
    public static Class<?> WorldClassmanuel;
    public static Method getChunkFromChunkCoordsManuel;
    public static Class<?> ChunkClassmanuel;
    public static Method getBlockMethodManuel;
    public static Class<?> BlockClassmanuel;
    public static Method getIdFromBlockMethodManuel;
    public static Class<?> EntityPlayerClassmanuel;
    public static Class<?> EntityCreature;
    public static Class<?> IAnimals;
    public static Class<?> EntityGolem;
    public static Method Minecraft_PlayerControllerMP_onPlayerDamageBlock;
    public static Field sideHit;
    public static Constructor<?> C04_CTOR_double_double_double_boolean;
    public static Field C04_x;
    public static Field C04_y;
    public static Field C04_z;
    public static Field C04_onGround;
    public static Class<?> CPacketPlayerAbilities;
    public static Field CPacketPlayerAbilities_invulnerable;
    public static Field CPacketPlayerAbilities_flying;
    public static Field CPacketPlayerAbilities_allowFlying;
    public static Field CPacketPlayerAbilities_creativeMode;
    public static Field CPacketPlayerAbilities_flySpeed;
    public static Field CPacketPlayerAbilities_walkSpeed;
    public static Class<?> CPacketConfirmTransaction;
    public static Constructor<?> CPacketConfirmTransaction_CTOR;
    public static Field CPacketConfirmTransaction_windowId;
    public static Field CPacketConfirmTransaction_uid;
    public static Field CPacketConfirmTransaction_accepted;
    public static Class<?> SPacketRespawn;
    public static Field SPacketRespawn_dimensionID;
    public static Field SPacketRespawn_difficulty;
    public static Field SPacketRespawn_gameType;
    public static Field SPacketRespawn_worldType;
    public static Constructor<?> SPacketRespawn_CTOR;
    public static Method SPacketRespawn_getDimensionID;
    public static Method SPacketRespawn_getDifficulty;
    public static Method SPacketRespawn_getGameType;
    public static Method SPacketRespawn_getWorldType;
    public static Class<?> S3DPacketDisplayScoreboard;
    public static Field S3D_positionField;
    public static Field S3D_scoreNameField;
    public static Constructor<?> S3D_CTOR_int_ScoreObjective;
    public static Field fallDistanceField;
    private static Method addToProcessPacket_Server;
    public static Object NetHandlerPlayServerInstance;
    public static Class<?> DiscordRPC_CLASS;
    public static Class<?> DiscordPresence_CLASS;
    public static Class<?> DiscordHandlers_CLASS;
    public static Class<?> DLL_CLASS;
    public static Class<?> RPMiniGames_CLASS;
    public static Constructor<?> DiscordPresence_CTOR;
    public static Constructor<?> DiscordHandlers_CTOR;
    public static Method DiscordRPC_initialize;
    public static Method DiscordRPC_updatePresence;
    public static Method DiscordRPC_shutdown;
    public static Method DiscordRPC_runCallbacks;
    public static Method DiscordRPC_clearPresence;
    public static Method DLL_initialize;
    public static Method DLL_updatePresence;
    public static Method DLL_shutdown;
    public static Method DLL_runCallbacks;
    public static Method DLL_clearPresence;
    public static Method RPMiniGames_generate;
    public static Method RPMiniGames_getDefault;
    public static Method RPMiniGames_getGameFromServer;
    public static Method getBlockReachMethod;
    private static MethodHandle reachHandle;
    public static Method spawnEffectParticle;
    public static Class<?> ItemClass;
    public static Class<?> ItemStackbaba;
    public static Field ItemStackbaba_stackSize;
    public static Field ItemStackbaba_itemDamage;
    public static Field ItemStackbaba_item;
    public static Method ItemStackbaba_getItem;
    public static Class<?> ItemArmor;
    private static Method worldRemoveEntity;
    public static Method getNetworkManagerMethod;
    public static Method closeChannelMethod;
    public static Class<?> C08PacketPlayerBlockPlacement;
    public static Constructor<?> C08_CTOR;
    public static Class<?> EnumHand;
    public static Object ENUM_HAND_RIGHT;
    public static Object ENUM_HAND_LEFT;
    public static Method drawString;
    public static Class<?> CraftRiseCaveSpiderClass;
    public static Class<?> CraftRiseSpiderClass;
    public static Class<?> CraftRisePigClass;
    public static Class<?> CraftRiseSheepClass;
    public static Class<?> CraftRiseCowClass;
    public static Class<?> CraftRiseMooshroomClass;
    public static Class<?> CraftRiseWolfClass;
    public static Class<?> CraftRiseChickenClass;
    public static Class<?> CraftRiseOcelotClass;
    public static Class<?> CraftRiseRabbitClass;
    public static Class<?> CraftRiseSilverfishClass;
    public static Class<?> CraftRiseEndermiteClass;
    public static Class<?> CraftRiseCreeperClass;
    public static Class<?> CraftRiseEndermanClass;
    public static Class<?> CraftRiseSnowmanClass;
    public static Class<?> CraftRiseSkeletonClass;
    public static Class<?> CraftRiseWitchClass;
    public static Class<?> CraftRiseBlazeClass;
    public static Class<?> CraftRisePigZombieClass;
    public static Class<?> CraftRiseZombieClass;
    public static Class<?> CraftRiseSlimeClass;
    public static Class<?> CraftRiseMagmaCubeClass;
    public static Class<?> CraftRiseGiantZombieClass;
    public static Class<?> CraftRiseGhastClass;
    public static Class<?> CraftRiseSquidClass;
    public static Class<?> CraftRiseVillagerClass;
    public static Class<?> CraftRiseIronGolemClass;
    public static Class<?> CraftRiseBatClass;
    public static Class<?> CraftRiseGuardianClass;
    public static Class<?> CraftRiseDragonClass;
    public static final List<Class<?>> CraftRiseMobClasses = new ArrayList<>();
    public static Class<?> C0EPacketClickWindowClass;
    public static Constructor<?> C0E_CTOR_FULL;
    public static Field C0E_windowIdField;
    public static Field C0E_slotIdField;
    public static Field C0E_usedButtonField;
    public static Field C0E_actionNumberField;
    public static Field C0E_clickedItemField;
    public static Field C0E_modeField;
    public static Object startDestroyBlockAction;
    public static Field inGameHasFocus;
    public static Method closeScreenMethod;
    public static Method m_getBlockId;
    public static Class<?> c_CRD;
    public static Constructor<?> c_CRD_ctor;
    public static Field c_CRD_fieldA;
    public static Field c_CRD_fieldD;
    public static Field c_CRD_fieldB;
    public static Field c_CRD_fieldC;
    public static Method c_CRD_setArray;
    public static Method c_CRD_getInt;
    public static Class<?> c_PacketListener;
    public static Class<?> CPacketKeepAlive;
    public static Field CPacketKeepAlive_key;
    public static Constructor<?> CPacketKeepAlive_ctor;
    public static Method CPacketKeepAlive_read;
    public static Method CPacketKeepAlive_write;
    public static Method CPacketKeepAlive_process;
    public static Constructor<?> BlockPos_int3_ctor;
    public static Constructor<?> BlockPos_double3_ctor;
    public static Method BlockPos_addInt3;
    public static Method BlockPos_addDouble3;
    public static Class<?> NetworkPlayerInfoClass;
    public static Method m_getPlayerInfo;
    public static Field f_ping;
    public static Method m_getGameProfile;
    public static Class<?> c_GameProfile;
    public static Class<?> EntityItemClass;
    public static Method EntityItem_getItemStack;
    public static Method playerSendMessage;
    public static Class<?> CraftriseItemClass;
    public static Field armorInventoryField;
    public static Field mainInventoryField;
    public static Field currentItemField;
    public static Field emptyItemStatic;
    public static Field numberFormatterField;
    public static Method getMaterial;
    public static Method isSolid;
    public static Method getName;
    public static Method getDefaultState;
    public static Class<?> BlockState;
    public static Class<?> c_KeyBinding;
    public static Field f_KeyBinding_pressed;
    public static Object sneakKeybind;
    public static Field renderYawOffset;
    public static Field rotationYawHead;
    public static Field prevRenderYawOffset;
    public static Field prevRotationYawHead;
    public static void Starter() throws Exception {
     ClearLogs();
     
     Minecraft();
     EntityPlayerSP();
     AbstractClientPlayer();
     NetworkPlayerInfo();
     EntityPlayer();
     EntityLivingBase();
     Entity();
     theMinecraft();
     getThePlayer();
     MotionContainer();
     worldObj();
     getDistanceToEntity();
     PlayerEntitiesList();
     SendQueue();
     C02PacketUseEntityAction();
     C02PacketUseEntityAndPacketClass();
     C0APacketAnimation();
     SendPacket();
     IChatComponent();
     ChatComponentStyle();
     ChatComponentText();
     AddChatMessage();
     GuiIngame();
     renderGameOverlay();
     ResourceLocation();
     FontRenderer();
     GameSettings();
     mapPacketBufferClass();
     KeyBinding();
     KeyBindingOnTick();
     GuiScreenMethods();
     displayGuiScreen();
     rectMethods();
     currentScreen();
     DynamicTexture();
     AbstractTexture();
     NetworkHandler();
     S18PacketEntityTeleport();
     TextureManager();
     RenderManager();
     Config();
     EffectRenderer();
     getFlag();
     FloatContainer();
     PlayerControllerMP();
     GuiChest();
     ItemBlock();
     getHeldItem();
     InventoryPlayer();
     playerController();
     RendererMappings();
     directINetHandlerPlayServer();
     findChatMessageClass();
     mapModelRenderer(Main.getLoadedClasses());
     mapSPacketJoinGame();
     mapRayTraceResult();
     mapRayTraceAndSideHit();
     mapRenderArmFields();
     mapCPacketCustomPayloadByContent();
     mapSPacketCustomPayloadByContent();
     mapS08PacketPlayerPosLook();
     mapC03C05C06();
     mapFallDistance();
     directINetHandlerPlayServer();
     addToProcessPacket_Server();
     findNetHandlerPlayServerInstance();
     mapCPacketPlayerDigging();
     mapBlockBedAndAir18();
     mapC00PacketKeepAlive();
     mapForwardKey();
     mapC0BPacketEntityAction();
     mapBlockPos();
     mapIsSingleplayer();
     mapReachDistance();
     mapCPacketEntityAction_Action();
     mapEntityMob();
     mapEntityActionEnum();
     mapManuels();
     mapC0EPacketClickWindow();
     mapThirdPersonView();
     mapAttackDelayField();
     mapEntityAgeable();
     
     mapEntityAnimal();
     mapEntityCreature();
     mapIAnimals();
     mapEntityGolem();
     mapEntityVillager();
     mapOnPlayerDamageBlock();
     mapC04PacketPlayerPosition();
     mapCPacketPlayerAbilities();
     mapCPacketConfirmTransaction();
     mapSPacketRespawn();
     mapS3DPacketDisplayScoreboard();
     mapFallDistance();
     mapHurtTime();
     mapDiscordRPC();
     MapWorldRemove();
 
     
     mapNetworkManager();
     mapC08();
     mapPacketListener();
     mapCPacketKeepAlive();
     mapCR_D();
     mapSneakKey();
     mapCloseScreen();
     mapPlayerSendMessage();
     mapEntityItem();
     mapItemStack();
     mapItem();
 
     
     mapBodyLeanFields();
     mapBlock();
     mapCraftriseItemClass();
     mapInventoryContainerField();
     
     Others();
   }
 
 
 
 
   
   private static Method findMethod(Class<?> clazz, int modifiers, Class<?> returnType, Class<?>... paramTypes) {
     if (clazz == null) return null;
 
 
 
 
     
     Method method = Arrays.<Method>stream(clazz.getDeclaredMethods()).filter(m -> ((m.getModifiers() & modifiers) == (modifiers & 0xD) && m.getReturnType() == returnType && Arrays.equals((Object[])m.getParameterTypes(), (Object[])paramTypes))).findFirst().orElse(null);
     return method;
   }
   
   public static Field findField(Class<?> clazz, Class<?> type, int modifiers) {
     if (clazz == null) return null;
 
 
     
     Field field = Arrays.<Field>stream(clazz.getDeclaredFields()).filter(f -> (f.getType() == type && (f.getModifiers() & modifiers) == modifiers)).findFirst().orElse(null);
     return field;
   }
   
   private static Field getFieldOfType(Class<?> clazz, Class<?> type) {
     for (Field f : clazz.getDeclaredFields()) {
       if (f.getType() == type) return f; 
     } 
     return null;
   }
   
   public static void Minecraft() {
     if (Minecraft != null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (containsMinecraftFields(clazz)) {
         Minecraft = clazz;
         return;
       } 
     } 
     log("[-] Error -> Minecraft class not found!");
   }
   
   public static void theMinecraft() {
     if (theMinecraft != null || Minecraft == null)
       return;  theMinecraft = findField(Minecraft, Minecraft, 9);
     if (theMinecraft == null) {
       log("[-] Error -> theMinecraft field not found!");
     }
   }
   
   public static void worldClient() {
     if (WorldClient != null || World == null) {
       return;
     }
     for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (clazz != World && 
         World.isAssignableFrom(clazz) && !Modifier.isAbstract(clazz.getModifiers())) {
         
         WorldClient = clazz;
         log("[+] WorldClient: " + clazz.getName());
         return;
       } 
     } 
     log("[-] Error -> WorldClient class not found!");
   }
   
   public static Object getMinecraftInstance() {
     try {
       if (theMinecraft == null) {
         theMinecraft();
       }
       return (theMinecraft != null) ? theMinecraft.get((Object)null) : null;
     } catch (Throwable t) {
       log("[-] Error -> Failed to get Minecraft instance: " + t.getMessage());
       return null;
     } 
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static void stepHeight() {
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static void playerController() {
     if (theMinecraft == null || Minecraft == null || PlayerControllerMP == null)
       return; 
     playerController = findField(Minecraft, PlayerControllerMP, 1);
     
     if (playerController == null) {
       log("[-] Error -> playerController field not found!");
     }
   }
   
   public static void worldObj() {
     if (worldObj != null || EntityClass == null)
       return;  worldObj = findField(EntityClass, World, 1);
     if (worldObj == null) {
       log("[-] Error -> worldObj field not found!");
     }
   }
   
   public static void getTheWorld() {
     if (getTheWorld != null || Minecraft == null || World == null)
       return;  getTheWorld = findMethod(Minecraft, 1, World, new Class[0]);
     if (getTheWorld == null) {
       log("[-] Error -> getTheWorld method not found!");
     }
   }
 
   
   public static void getThePlayer() {
     if (getThePlayer != null || Minecraft == null || EntityPlayerSP == null)
       return;  getThePlayer = findMethod(Minecraft, 1, EntityPlayerSP, new Class[0]);
     if (getThePlayer == null)
       log("[-] Error -> getThePlayer method not found!"); 
   }
   
   public static void addToSendQueue() {
     if (NetHandlerPlayClient == null || PacketClass == null) {
       log("[-] Error -> NetHandlerPlayClient veya PacketClass bulunmamış!");
 
 
       
       return;
     } 
 
     
     addToSendQueue = Arrays.<Method>stream(ReflectionUtils.getAllMethods(NetHandlerPlayClient)).filter(m -> (m.getParameterCount() == 1)).filter(m -> (m.getParameterTypes()[0] == PacketClass)).findFirst().orElse(null);
     
     if (addToSendQueue != null) {
       log("[+] addToSendQueue method bulundu: " + addToSendQueue.getName());
     } else {
       log("[-] Error -> addToSendQueue method bulunamadı!");
     } 
   }
 
   
   public static void EntityPlayerSP() {
     if (EntityClass != null || Minecraft == null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Check_EntityPlayerSP(clazz)) {
         EntityPlayerSP = clazz;
         return;
       } 
     } 
     log("[-] Error -> EntityPlayerSP classes not found!");
   }
   
   public static void AbstractClientPlayer() {
     if (EntityClass != null || Minecraft == null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Check_EntityPlayerSP(clazz)) {
         AbstractClientPlayer = clazz.getSuperclass();
         return;
       } 
     } 
     log("[-] Error -> AbstractClientPlayer classes not found!");
   }
   
   public static void EntityPlayer() {
     if (EntityClass != null || Minecraft == null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Check_EntityPlayerSP(clazz)) {
         EntityPlayer = AbstractClientPlayer.getSuperclass();
         return;
       } 
     } 
     log("[-] Error -> EntityPlayer classes not found!");
   }
   
   public static void EntityLivingBase() {
     if (EntityClass != null || Minecraft == null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Check_EntityPlayerSP(clazz)) {
         EntityLivingBase = EntityPlayer.getSuperclass();
         return;
       } 
     } 
     log("[-] Error -> EntityPlayer classes not found!");
   }
   
   public static void Entity() {
     if (EntityClass != null || Minecraft == null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Check_EntityPlayerSP(clazz)) {
         EntityClass = EntityLivingBase.getSuperclass();
         return;
       } 
     } 
     log("[-] Error -> Entity classes not found!");
   }
   
   public static void MotionContainer() {
     if (MotionContainer != null || EntityClass == null) {
       return;
     }
     List<Field> allFields = new ArrayList<>();
     allFields.addAll(Arrays.asList(EntityClass.getFields()));
     try {
       allFields.addAll(Arrays.asList(EntityClass.getDeclaredFields()));
     } catch (Exception exception) {}
 
 
     
     for (Field f : allFields) {
       try {
         Class<?> type = f.getType();
         if (type.isPrimitive() || type.getName().startsWith("java.")) {
           continue;
         }
         Field[] innerFields = type.getDeclaredFields();
 
         
         long doubleFieldCount = Arrays.<Field>stream(innerFields).filter(inner -> (inner.getType() == double.class)).count();
 
 
 
         
         long doubleMethodCount = Arrays.<Method>stream(type.getDeclaredMethods()).filter(m -> (m.getReturnType() == double.class && m.getParameterCount() == 0)).count();
 
         
         if (doubleFieldCount >= 2L || doubleMethodCount >= 2L) {
           MotionContainer = type;
           log("[+] MotionContainer found: " + type.getName() + " (doubleFields: " + doubleFieldCount + ", doubleMethods: " + doubleMethodCount + ")");
 
           
           if (motionX == null || motionY == null || motionZ == null) {
             mapMotionFieldsFromContainer(f);
           }
           return;
         } 
       } catch (Exception exception) {}
     } 
 
     
     log("[-] Error -> MotionContainer class not found!");
   }
 
   
   private static void mapMotionFieldsFromContainer(Field containerField) {
     try {
       Class<?> containerType = containerField.getType();
       Field[] fields = containerType.getDeclaredFields();
 
 
 
 
       
       List<Field> doubleFields = (List<Field>)Arrays.<Field>stream(fields).filter(f -> (f.getType() == double.class)).collect(Collectors.toList());
       
       if (doubleFields.size() >= 3) {
         
         if (motionX == null) {
           motionX = containerField;
           log("[+] Mapped motionX container: " + containerField.getName());
         } 
         if (motionY == null && doubleFields.size() > 1) {
           motionY = containerField;
           log("[+] Mapped motionY container: " + containerField.getName());
         } 
         if (motionZ == null && doubleFields.size() > 2) {
           motionZ = containerField;
           log("[+] Mapped motionZ container: " + containerField.getName());
         } 
       } 
     } catch (Exception e) {
       log("[-] Error mapping motion fields from container: " + e.getMessage());
     } 
   }
 
 
   
   public static void getDistanceToEntity() {
     getDistanceToEntity = Arrays.<Method>stream(ReflectionUtils.getAllMethods(EntityClass)).filter(m -> (m.toString().contains("public float") && m.getParameterCount() == 1 && m.getParameterTypes()[0].equals(EntityClass))).findFirst().orElse(null);
   }
   
   public static float getDistanceToEntity(Object self, Object other) {
     try {
       if (getDistanceToEntity != null) {
         return ((Float)getDistanceToEntity.invoke(self, new Object[] { other })).floatValue();
       }
     } catch (Throwable t) {
       log("[-] getDistanceToEntity invoke error: " + t);
     } 
     return 9999.0F;
   }
 
 
 
 
 
   
   public static void getDistanceXZ() {
     getDistanceXZ = Arrays.<Method>stream(ReflectionUtils.getAllMethods(EntityClass)).filter(m -> m.toString().contains("public float")).filter(m -> (m.getParameterCount() == 1)).filter(m -> m.getParameterTypes()[0].equals(EntityClass)).findFirst().orElse(null);
   }
   
   public static float getDistanceXZ(Object self, Object other) {
     try {
       double x1 = Entity.getPosX(self);
       double z1 = Entity.getPosZ(self);
       double x2 = Entity.getPosX(other);
       double z2 = Entity.getPosZ(other);
       
       return (float)Math.sqrt(Math.pow(x1 - x2, 2.0D) + Math.pow(z1 - z2, 2.0D));
     } catch (Throwable t) {
       log("[-] getDistanceXZ manual calc error: " + t);
       return 9999.0F;
     } 
   }
 
   
   public static void PlayerEntitiesList() {
     playerEntitiesList = Reflector.findListUsingParam(World, EntityPlayer);
   }
   
   public static void SendQueue() {
     sendQueue = Reflector.getFieldByType(EntityPlayerSP, NetHandlerPlayClient);
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static void NetworkPlayerInfo() {
     Field playerInfoField = Arrays.<Field>stream(ReflectionUtils.getAllFields(AbstractClientPlayer)).filter(field -> !field.getType().equals(String.class)).filter(field -> !field.getType().equals(int.class)).filter(field -> !field.toString().contains("static")).filter(field -> Modifier.isPrivate(field.getModifiers())).filter(field -> { Set<Class<?>> publicStaticTypes = (Set<Class<?>>)Arrays.<Field>stream(ReflectionUtils.getAllFields(AbstractClientPlayer)).filter(()).map(Field::getType).collect(Collectors.toSet()); return !publicStaticTypes.contains(field.getType()); }).findFirst().orElse(null);
     playerInfo = playerInfoField;
     NetworkPlayerInfo = playerInfo.getType();
   }
   
   public static void C02PacketUseEntityAction() {
     C02PacketUseEntityAction = Reflector.findClassUsingFieldNames(new String[] { "ATTACK", "INTERACT_AT" });
   }
   
   public static void C02PacketUseEntityAndPacketClass() {
     if (C02PacketUseEntityAction != null) {
       C02PacketUseEntity = Reflector.findClassByName(Reflector.getOuterClassName(C02PacketUseEntityAction.getName()));
       Class<?>[] interfaces = C02PacketUseEntity.getInterfaces();
       PacketClass = (interfaces.length > 0) ? interfaces[0] : null;
     } 
   }
   
   public static void SendPacket() {
     sendPacket = Reflector.findSpecificMethod(NetHandlerPlayClient, PacketClass);
   }
   
   public static void C0APacketAnimation() {
     C0APacketAnimation = Reflector.findSwingPacket();
   }
   
   public static void IChatComponent() {
     for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Check_IChatComponent(clazz)) {
         IChatComponent = clazz;
         break;
       } 
     } 
   }
   
   public static void ChatComponentStyle() {
     for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Check_ChatComponentStyle(clazz)) {
         ChatComponentStyle = clazz;
         break;
       } 
     } 
   }
   
   public static void ChatComponentText() {
     for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Check_ChatComponentText(clazz)) {
         ChatComponentText = clazz;
         break;
       } 
     } 
   }
   
   public static void AddChatMessage() {
     for (Method method : EntityPlayerSP.getDeclaredMethods()) {
       Class<?>[] params = method.getParameterTypes();
       if (params.length == 1 && params[0] == IChatComponent) {
         addChatMessage = method;
         break;
       } 
     } 
   }
   
   public static void sendPacket(Object packet) {
     try {
       Object mc = theMinecraft.get((Object)null);
       Object player = getThePlayer.invoke(mc, new Object[0]);
       Object connection = getSendQueue.invoke(player, new Object[0]);
       sendPacket.invoke(connection, new Object[] { packet });
     } catch (Throwable t) {
       log("[sendPacket] Hata: " + t);
     } 
   }
 
 
   
   public static void mapStartDestroyBlockAction() {
     try {
       Object[] actions = CPacketPlayerDiggingActionEnum.getEnumConstants();
       if (actions != null && actions.length > 0) {
         
         startDestroyBlockAction = actions[0];
         log("[Mapper] startDestroyBlockAction bulundu (ordinal 0).");
       } 
     } catch (Throwable t) {
       log("[Mapper] startDestroyBlockAction bulunamadı: " + t);
     } 
   }
 
   
   public static Class<?> S18PacketEntityTeleport() {
     List<Class<?>> classes = Reflector.getLoadedClasses();
     Class<?> packetClass = PacketClass;
 
     
     for (Class<?> clazz : classes) {
       if (packetClass.isAssignableFrom(clazz)) {
         Constructor[] arrayOfConstructor = (Constructor[])clazz.getDeclaredConstructors();
         if (arrayOfConstructor.length < 3)
           continue; 
         for (Constructor<?> constructor : arrayOfConstructor) {
           Class<?>[] parameterTypes = constructor.getParameterTypes();
           if (parameterTypes.length == 7 && parameterTypes[0] == int.class && parameterTypes[1] == int.class && parameterTypes[2] == int.class && parameterTypes[3] == int.class && parameterTypes[4] == byte.class && parameterTypes[5] == byte.class && parameterTypes[6] == boolean.class) {
             S18PacketEntityTeleport = clazz;
             return clazz;
           } 
         } 
       } 
     } 
     return null;
   }
   
   public static void GuiIngame() {
     if (GuiIngame != null)
       return;  for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> clazz = iterator.next();
       if (Arrays.<Field>stream(clazz.getDeclaredFields())
         .anyMatch(f -> (Modifier.isPrivate(f.getModifiers()) && Modifier.isStatic(f.getModifiers()) && Modifier.isFinal(f.getModifiers()) && Map.class.isAssignableFrom(f.getType()))) && 
 
 
         
         Arrays.<Field>stream(clazz.getDeclaredFields())
         .anyMatch(f -> (Modifier.isProtected(f.getModifiers()) && Modifier.isFinal(f.getModifiers()) && f.getType() == Minecraft)) && 
 
         
         Arrays.<Method>stream(clazz.getDeclaredMethods())
         .anyMatch(m -> (Modifier.isPublic(m.getModifiers()) && (m.getParameterTypes()).length == 1 && m.getParameterTypes()[0] == float.class))) {
 
         
         GuiIngame = clazz;
         return;
       }  }
     
     log("[-] Error -> GuiIngame class not found!");
   }
   
   public static void renderGameOverlay() {
     renderGameOverlay = findMethod(GuiIngame, 1, void.class, new Class[] { float.class });
     if (renderGameOverlay == null) {
       log("[-] Error -> renderGameOverlay method not found!");
     }
   }
   
   public static void ResourceLocation() {
     if (ResourceLocation != null || GuiIngame == null)
       return;  Class<?> foundClass = null;
     int matchingFieldCount = 0;
     try {
       for (Field field : GuiIngame.getDeclaredFields()) {
         if (Modifier.isPrivate(field.getModifiers()) && 
           Modifier.isStatic(field.getModifiers()) && 
           Modifier.isFinal(field.getModifiers())) {
           if (foundClass == null) foundClass = field.getType(); 
           if (field.getType() == foundClass) matchingFieldCount++; 
         } 
       } 
       if (matchingFieldCount == 3 && foundClass != null) {
         ResourceLocation = foundClass;
       } else {
         log("[-] Error -> ResourceLocation not found. Found: " + matchingFieldCount);
       } 
     } catch (SecurityException e) {
       log("[-] Error -> ResourceLocation - Security restriction: " + e.getMessage());
     } 
   }
   
   public static void FontRenderer() {
     if (FontRenderer != null)
       return;  SimpleClassMatcher fontRenderer = new SimpleClassMatcher(new MethodFilter[0], new FieldFilter[] { new FieldFilter("private int[]"), new FieldFilter("public byte[]"), new FieldFilter("public float[]"), new FieldFilter("public float"), new FieldFilter("public float"), new FieldFilter("public float"), new FieldFilter("public float") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = fontRenderer.matchFrom((Class[])ClassUtils.getClasses().toArray((Object[])new Class[0]));
     FontRenderer = (matched.length > 0) ? matched[0] : null;
     if (FontRenderer == null) {
       log("[-] Error -> FontRenderer not found!");
     }
   }
   
   public static void mapIsSingleplayer() {
     if (isSingleplayer != null || Minecraft == null)
       return; 
     try {
       Method bestCandidate = null;
       
       for (Method m : Minecraft.getDeclaredMethods()) {
         if (m.getParameterCount() == 0 && 
           m.getReturnType() == boolean.class) {
 
           
           boolean hasIntegratedServerField = false;
           
           for (Field f : Minecraft.getDeclaredFields()) {
             Class<?> type = f.getType();
 
             
             if (!type.isPrimitive() && !type.isArray())
             {
               
               if (implementsServerInterface(type) || extendsServerBase(type)) {
                 hasIntegratedServerField = true;
                 
                 break;
               } 
             }
           } 
           if (hasIntegratedServerField) {
             bestCandidate = m;
             break;
           } 
         } 
       } 
       if (bestCandidate != null) {
         bestCandidate.setAccessible(true);
         isSingleplayer = bestCandidate;
         log("[+] isSingleplayer method found via type hierarchy analysis: " + bestCandidate);
       } else {
         log("[-] Error -> isSingleplayer method not found!");
       } 
     } catch (Throwable t) {
       log("[-] Error -> mapIsSingleplayer: " + t);
     } 
   }
 
   
   private static boolean implementsServerInterface(Class<?> cls) {
     for (Class<?> iface : cls.getInterfaces()) {
       if (iface.getSimpleName().endsWith("Server") && iface != Object.class)
         return true; 
     } 
     return false;
   }
   
   private static boolean extendsServerBase(Class<?> cls) {
     Class<?> superCls = cls.getSuperclass();
     while (superCls != null && superCls != Object.class) {
       if (superCls.getSimpleName().endsWith("Server"))
         return true; 
       superCls = superCls.getSuperclass();
     } 
     return false;
   }
 
   
   public static void RendererMappings() {
     if (RenderManager == null) {
       RenderManager = findRenderManagerClass();
       if (RenderManager != null) { log("[+] RenderManager = " + RenderManager.getName()); }
       else { log("[-] Error -> RenderManager not found!"); }
     
     } 
     
     if (getRenderManager == null && Minecraft != null && RenderManager != null) {
       getRenderManager = findZeroArgGetterReturning(Minecraft, RenderManager);
       if (getRenderManager != null) { log("[+] getRenderManager()"); }
       else { log("[-] Error -> getRenderManager not found!"); }
     
     } 
     
     if (skinMap == null && getSkinMap == null && RenderManager != null) {
       Map<Field, Integer> stringKeyMaps = findMapFieldsWithKey(RenderManager, String.class);
       skinMap = pickFirstField(stringKeyMaps);
       if (skinMap != null) { log("[+] skinMap field = " + skinMap.getName()); }
       else
       { getSkinMap = findZeroArgGetterReturning(RenderManager, Map.class, String.class);
         if (getSkinMap != null) { log("[+] getSkinMap() method"); }
         else { log("[-] Error -> skinMap not found!"); }
          }
     
     }  if (entityRenderMap == null && getEntityRenderMap == null && RenderManager != null) {
       Map<Field, Integer> classKeyMaps = findMapFieldsWithKey(RenderManager, Class.class);
       entityRenderMap = pickFirstField(classKeyMaps);
       if (entityRenderMap != null) { log("[+] entityRenderMap field = " + entityRenderMap.getName()); }
       else
       { getEntityRenderMap = findZeroArgGetterReturning(RenderManager, Map.class, Class.class);
         if (getEntityRenderMap != null) { log("[+] getEntityRenderMap() method"); }
         else { log("[-] Error -> entityRenderMap not found!"); }
          }
     
     } 
     
     if (LayerRenderer == null) {
       LayerRenderer = findLayerRendererInterface();
       if (LayerRenderer != null) { log("[+] LayerRenderer = " + LayerRenderer.getName()); }
       else { log("[-] Warn -> LayerRenderer interface not found (fallback ok)."); }
     
     } 
     
     tryInferRenderPlayerAndLayerList();
   }
   
   public static void getSendQueue() {
     if (EntityPlayerSP == null) {
       log("[-] Error -> EntityPlayerSP null, getSendQueue yapılamadı!");
       
       return;
     } 
     for (Method m : EntityPlayerSP.getDeclaredMethods()) {
       
       if (m.getParameterCount() == 0 && NetHandlerPlayClient != null && m
         
         .getReturnType().equals(NetHandlerPlayClient)) {
         m.setAccessible(true);
         getSendQueue = m;
         log("[Mapper] getSendQueue bulundu: " + m.getName());
         
         return;
       } 
     } 
     log("[-] getSendQueue method not found!");
   }
 
 
   
   private static Class<?> findRenderManagerClass() {
     if (Main.classesR == null) return null; 
     Class<?> best = null;
     int bestScore = -1;
     
     for (Class<?> c : Main.classesR) {
       try {
         String n = c.getName();
         if ((n.startsWith("craftrise") || n.startsWith("crsecond")) && 
           !c.isInterface() && !c.isEnum() && !Modifier.isAbstract(c.getModifiers()))
         
         { int maps = 0, mapGetters = 0;
           for (Field f : c.getDeclaredFields()) {
             if (Map.class.isAssignableFrom(f.getType())) maps++; 
           } 
           for (Method m : c.getDeclaredMethods()) {
             if (m.getParameterCount() == 0 && Map.class.isAssignableFrom(m.getReturnType())) mapGetters++; 
           } 
           int score = maps * 2 + mapGetters;
           if (maps >= 2 && score > bestScore) { bestScore = score; best = c; }  } 
       } catch (Throwable throwable) {}
     } 
     return best;
   }
   
   private static Method findZeroArgGetterReturning(Class<?> owner, Class<?> retType) {
     for (Method m : owner.getDeclaredMethods()) {
       if (m.getParameterCount() == 0 && m.getReturnType() == retType) {
         m.setAccessible(true); return m;
       } 
     } 
     return null;
   }
 
 
 
   
   private static Method findZeroArgGetterReturning(Class<?> owner, Class<?> retRaw, Class<?> wantKey) {
     Method best = null;
     for (Method m : owner.getDeclaredMethods()) {
       if (m.getParameterCount() == 0 && 
         retRaw.isAssignableFrom(m.getReturnType())) {
         
         boolean prefer = false;
         try {
           Type gt = m.getGenericReturnType();
           if (gt instanceof ParameterizedType) {
             Type[] args = ((ParameterizedType)gt).getActualTypeArguments();
             if (args.length == 2 && args[0] instanceof Class && args[0] == wantKey) prefer = true; 
           } 
         } catch (Throwable throwable) {}
         m.setAccessible(true);
         if (prefer) return m; 
         if (best == null) best = m; 
       } 
     }  return best;
   }
 
 
 
 
   
   private static Map<Field, Integer> findMapFieldsWithKey(Class<?> owner, Class<?> keyType) {
     Map<Field, Integer> out = new LinkedHashMap<>();
     for (Field f : owner.getDeclaredFields()) {
       if (Map.class.isAssignableFrom(f.getType())) {
         int score = 0;
         try {
           Type g = f.getGenericType();
           if (g instanceof ParameterizedType) {
             Type[] a = ((ParameterizedType)g).getActualTypeArguments();
             if (a.length == 2) {
               if (a[0] instanceof Class && a[0] == keyType) score += 3; 
               if (a[1] instanceof Class && ((Class)a[1]).getName().contains("Render")) score++; 
             } 
           } 
         } catch (Throwable throwable) {}
         f.setAccessible(true);
         out.put(f, Integer.valueOf(score));
       } 
     }  return out;
   }
   
   private static Field pickFirstField(Map<Field, Integer> scored) {
     Field best = null; int bestScore = -999;
     for (Map.Entry<Field, Integer> e : scored.entrySet()) {
       if (((Integer)e.getValue()).intValue() > bestScore) { bestScore = ((Integer)e.getValue()).intValue(); best = e.getKey(); }
     
     }  return best;
   }
 
   
   private static Class<?> findLayerRendererInterface() {
     if (Main.classesR == null) return null; 
     for (Class<?> c : Main.classesR) {
       try {
         if (c.isInterface())
         { String n = c.getName();
           if (n.startsWith("craftrise") || n.startsWith("crsecond"))
           
           { int voids = 0, bool0 = 0, floatsInVoid = 0;
             for (Method m : c.getMethods()) {
               if (m.getReturnType() == void.class) {
                 voids++;
                 for (Class<?> p : m.getParameterTypes()) { if (p == float.class) floatsInVoid++;  } 
               } else if (m.getReturnType() == boolean.class && m.getParameterCount() == 0) {
                 bool0++;
               } 
             } 
             
             if (voids >= 1 && bool0 >= 1 && floatsInVoid >= 3) return c;  }  } 
       } catch (Throwable throwable) {}
     } 
     return null;
   }
 
 
 
 
   
   private static void tryInferRenderPlayerAndLayerList() {
     try {
       Object mc = (theMinecraft != null) ? theMinecraft.get((Object)null) : null;
       if (mc == null)
         return; 
       Object rm = null;
       if (getRenderManager != null) rm = getRenderManager.invoke(mc, new Object[0]); 
       if (rm == null)
       {
         if (RenderManager != null)
           for (Field f : mc.getClass().getDeclaredFields()) {
             if (f.getType() == RenderManager) {
               f.setAccessible(true);
               rm = f.get(mc);
               if (rm != null)
                 break; 
             } 
           }  
       }
       if (rm == null)
         return; 
       Map<?, ?> skins = null;
       if (skinMap != null) skins = (Map<?, ?>)skinMap.get(rm); 
       if (skins == null && getSkinMap != null) skins = (Map<?, ?>)getSkinMap.invoke(rm, new Object[0]); 
       if (skins == null || skins.isEmpty())
         return; 
       Object anyRenderer = null;
       Iterator iterator = skins.values().iterator(); if (iterator.hasNext()) Object v = iterator.next(); 
       if (anyRenderer == null) {
         return;
       }
       if (RenderPlayer == null) {
         RenderPlayer = anyRenderer.getClass();
         log("[+] RenderPlayer = " + RenderPlayer.getName());
       } 
 
       
       if (layerRenderers == null) {
         Field lf = findListFieldInHierarchy(anyRenderer.getClass());
         if (lf != null) {
           layerRenderers = lf;
           log("[+] layerRenderers = " + layerRenderers.getName());
         } else {
           log("[-] Warn -> layerRenderers not found.");
         } 
       } 
     } catch (Throwable t) {
       log("[-] tryInferRenderPlayerAndLayerList err: " + t);
     } 
   }
   
   private static Field findListFieldInHierarchy(Class<?> type) {
     Class<?> c = type;
     while (c != null) {
       Field candidate = null;
       int count = 0;
       for (Field f : c.getDeclaredFields()) {
         if (List.class.isAssignableFrom(f.getType())) {
           candidate = f;
           count++;
         } 
       } 
       if (count == 1 && candidate != null) { candidate.setAccessible(true); return candidate; }
       
       if (count > 1) {
         for (Field f : c.getDeclaredFields()) {
           if (List.class.isAssignableFrom(f.getType())) {
             f.setAccessible(true);
             return f;
           } 
         } 
       }
       c = c.getSuperclass();
     } 
     return null;
   }
 
   
   public static void getLoadedEntityList() {
     SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public java.util.List") }, new FieldFilter[] { new FieldFilter("public boolean"), new FieldFilter("public boolean"), new FieldFilter("public boolean") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = matcher.matchFrom(Main.classesR);
     if (matched.length > 0) {
       World = matched[0];
 
 
       
       getLoadedEntityList = Arrays.<Method>stream(World.getDeclaredMethods()).filter(m -> (List.class.isAssignableFrom(m.getReturnType()) && m.getParameterCount() == 0)).findFirst().orElse(null);
       
       log("[+] World: " + World);
       log("[+] getLoadedEntityList: " + getLoadedEntityList);
     } 
   }
 
 
   
   public static void GameSettings() {
     if (gameSettings != null || FontRenderer == null || Minecraft == null)
       return; 
     Constructor<?> targetConstructor = null;
     for (Constructor<?> constructor : FontRenderer.getDeclaredConstructors()) {
       Class<?>[] params = constructor.getParameterTypes();
       if (params.length == 4 && params[3] == boolean.class) {
         targetConstructor = constructor;
         break;
       } 
     } 
     if (targetConstructor != null) {
       GameSettings = targetConstructor.getParameterTypes()[0];
       gameSettings = findField(Minecraft, GameSettings, 1);
       if (gameSettings != null) {
         gameSettings.setAccessible(true);
       } else {
         log("[-] Error -> gameSettings field not found!");
       } 
     } else {
       log("[-] Error -> GameSettings not found! No suitable constructor.");
     } 
 
     
     inGameHasFocus = findField(Minecraft, boolean.class, 1);
     if (inGameHasFocus != null) {
       inGameHasFocus.setAccessible(true);
     } else {
       log("[-] Error -> inGameHasFocus field not found!");
     } 
   }
   
   public static void mapPacketBufferClass() {
     if (PacketBufferClass != null)
       return; 
     AtomicReference<Class<?>> byteBufInterfaceRef = new AtomicReference<>(null);
 
     
     for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> clazz = iterator.next();
       if (!clazz.isInterface()) {
         continue;
       }
       boolean hasByteMethods = Arrays.<Method>stream(clazz.getDeclaredMethods()).anyMatch(m -> {
             String name = m.getName().toLowerCase();
             return (name.contains("read") || name.contains("write"));
           });
       
       if (hasByteMethods) {
         byteBufInterfaceRef.set(clazz);
         
         break;
       }  }
     
     Class<?> byteBufInterface = byteBufInterfaceRef.get();
     if (byteBufInterface == null) {
       log("[-] ByteBuf interface not found!");
       
       return;
     } 
     
     for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (clazz.isInterface() || Modifier.isAbstract(clazz.getModifiers())) {
         continue;
       }
       boolean hasByteBufField = Arrays.<Field>stream(clazz.getDeclaredFields()).anyMatch(f -> (f.getType() == byteBufInterface));
 
       
       boolean hasByteBufCtor = Arrays.<Constructor<?>>stream(clazz.getDeclaredConstructors()).anyMatch(c -> Arrays.<Class<?>>stream(c.getParameterTypes()).anyMatch(()));
       
       if (hasByteBufField || hasByteBufCtor) {
         PacketBufferClass = clazz;
         log("[+] PacketBufferClass = " + PacketBufferClass.getName());
         
         return;
       } 
     } 
     log("[-] PacketBufferClass bulunamadı!");
   }
 
 
   
   public static void KeyBinding() {
     if (KeyBinding != null || GameSettings == null) {
       return;
     }
     Map<Class<?>, Long> fieldTypeCounts = (Map<Class<?>, Long>)Arrays.<Field>stream(GameSettings.getDeclaredFields()).filter(f -> (Modifier.isPublic(f.getModifiers()) && !f.getType().isPrimitive())).collect(Collectors.groupingBy(Field::getType, Collectors.counting()));
     for (Map.Entry<Class<?>, Long> entry : fieldTypeCounts.entrySet()) {
       if (((Long)entry.getValue()).longValue() >= 23L) {
         KeyBinding = entry.getKey();
         break;
       } 
     } 
     if (KeyBinding == null) {
       log("[-] Error -> KeyBinding not found!");
     }
   }
   
   public static void KeyBindingOnTick() {
     if (setKeyBindState != null || KeyBinding == null)
       return;  setKeyBindState = findMethod(KeyBinding, 9, void.class, new Class[] { Minecraft, int.class, boolean.class });
     isKeyDown = findMethod(KeyBinding, 1, boolean.class, new Class[0]);
     KeyBinding_onTick = findMethod(KeyBinding, 9, void.class, new Class[] { int.class });
     if (setKeyBindState == null) log("[-] Error -> setKeyBindState not found!"); 
     if (isKeyDown == null) log("[-] Error -> isKeyDown not found!"); 
     if (KeyBinding_onTick == null) log("[-] Error -> KeyBinding_onTick not found!"); 
   }
   
   public static Class<?> directINetHandlerPlayServer() {
     if (INetHandlerPlayServer != null) return INetHandlerPlayServer; 
     if (Main.classesR == null) {
       log("[-] Error -> classesR is null");
       return null;
     } 
     
     if (NetHandlerPlayClient == null) {
       log("[-] Error -> NetHandlerPlayClient not found, önce onu bulmalısın!");
       return null;
     } 
     
     Method[] clientMethods = NetHandlerPlayClient.getDeclaredMethods();
     
     for (Class<?> candidate : Main.classesR) {
       if (candidate.isInterface()) {
         
         Method[] candidateMethods = candidate.getDeclaredMethods();
         int matchingMethods = 0;
         
         for (Method cm : clientMethods) {
           for (Method dm : candidateMethods) {
             if (cm.getName().equals(dm.getName()) && 
               cm.getParameterCount() == dm.getParameterCount() && cm.getReturnType().equals(dm.getReturnType())) {
               Class<?>[] p1 = cm.getParameterTypes();
               Class<?>[] p2 = dm.getParameterTypes();
               boolean paramsMatch = true;
               for (int i = 0; i < p1.length; i++) {
                 if (!p1[i].equals(p2[i])) {
                   paramsMatch = false;
                   break;
                 } 
               } 
               if (paramsMatch) {
                 matchingMethods++;
                 
                 break;
               } 
             } 
           } 
         } 
         int clientMethodCount = clientMethods.length;
         if (clientMethodCount > 0 && matchingMethods >= clientMethodCount * 0.7D) {
           INetHandlerPlayServer = candidate;
           log("[+] directINetHandlerPlayServer found: " + candidate.getName() + " with " + matchingMethods + "/" + clientMethodCount + " method matches.");
           return candidate;
         } 
       } 
     } 
     log("[-] directINetHandlerPlayServer not found!");
     return null;
   }
 
 
   
   public static void CPacketPlayer() {
     if (CPacketPlayer != null)
       return;  if (Main.classesR == null) {
       log("[-] Error -> classesR is null");
       
       return;
     } 
     Class<?> inethandlerPlayServer = INetHandlerPlayServer;
     if (inethandlerPlayServer == null) {
       log("[-] Error -> INetHandlerPlayServer not set in Mapper");
       
       return;
     } 
     
     Class<?> found = null;
     for (Class<?> c : Main.classesR) {
       if (!c.isInterface() && !c.isEnum() && !Modifier.isAbstract(c.getModifiers())) {
         for (Method m : c.getDeclaredMethods()) {
           if (m.getReturnType() == void.class && 
             m.getParameterCount() == 1 && 
             m.getParameterTypes()[0] == inethandlerPlayServer) {
             found = c;
             break;
           } 
         } 
         if (found != null)
           break; 
       } 
     }  if (found == null) {
       log("[-] Error -> CPacketPlayer class not found");
       
       return;
     } 
     CPacketPlayer = found;
     log("[+] CPacketPlayer = " + CPacketPlayer.getName());
 
     
     Field[] declared = CPacketPlayer.getDeclaredFields();
     int dcount = 0, fcount = 0, bcount = 0;
     for (Field fld : declared) {
       try {
         fld.setAccessible(true);
         Class<?> t = fld.getType();
         if (t == double.class) {
           if (dcount == 0) { xField = fld; }
           else if (dcount == 1) { yField = fld; }
           else if (dcount == 2) { zField = fld; }
            dcount++;
         } else if (t == float.class) {
           if (fcount == 0) { yawField = fld; }
           else if (fcount == 1) { pitchField = fld; }
            fcount++;
         } else if (t == boolean.class) {
           if (bcount == 0) { onGroundField = fld; }
           else if (bcount == 1) { movingField = fld; }
           else if (bcount == 2) { rotatingField = fld; }
            bcount++;
         } 
       } catch (Throwable throwable) {}
     } 
     
     log("[+] Fields detected: doubles=" + dcount + " floats=" + fcount + " bools=" + bcount);
     log("[+] x=" + xField + " y=" + yField + " z=" + zField);
     log("[+] yaw=" + yawField + " pitch=" + pitchField);
     log("[+] onGround=" + onGroundField + " moving=" + movingField + " rotating=" + rotatingField);
 
     
     for (Constructor<?> ctor : CPacketPlayer.getDeclaredConstructors()) {
       try {
         ctor.setAccessible(true);
         Class<?>[] ps = ctor.getParameterTypes();
         if (ps.length == 0) { ctorEmpty = ctor; }
         else if (ps.length == 1 && ps[0] == boolean.class) { ctorOnGround = ctor; } 
       } catch (Throwable throwable) {}
     } 
     log("[+] ctorEmpty=" + ctorEmpty + " ctorOnGround=" + ctorOnGround);
 
     
     for (Class<?> inner : CPacketPlayer.getDeclaredClasses()) {
       
       try {
         for (Constructor<?> c : inner.getDeclaredConstructors()) {
           try {
             Class<?>[] ps = c.getParameterTypes();
             if (ps.length == 4 && ps[0] == double.class && ps[1] == double.class && ps[2] == double.class && ps[3] == boolean.class) {
               C04PacketPlayerPosition = inner;
               ctorC04 = c;
             } else if (ps.length == 3 && ps[0] == float.class && ps[1] == float.class && ps[2] == boolean.class) {
               C05PacketPlayerLook = inner;
               ctorC05 = c;
             } else if (ps.length == 6 && ps[0] == double.class && ps[1] == double.class && ps[2] == double.class && ps[3] == float.class && ps[4] == float.class && ps[5] == boolean.class) {
               
               C06PacketPlayerPosLook = inner;
               ctorC06 = c;
             } 
           } catch (Throwable throwable) {}
         } 
       } catch (Throwable throwable) {}
     } 
     
     log("[+] Inner classes: C04=" + C04PacketPlayerPosition + " ctorC04=" + ctorC04);
     log("[+] Inner classes: C05=" + C05PacketPlayerLook + " ctorC05=" + ctorC05);
     log("[+] Inner classes: C06=" + C06PacketPlayerPosLook + " ctorC06=" + ctorC06);
 
     
     if (xField == null || yField == null || zField == null) {
       log("[-] Warn -> one of x/y/z fields is null");
     }
     if (yawField == null || pitchField == null) {
       log("[-] Warn -> yaw or pitch field is null");
     }
     if (onGroundField == null) {
       log("[-] Warn -> onGround field is null");
     }
   }
   
   private static void MapWorldRemove() {
     if (worldRemoveEntity != null)
       return;  try {
       for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         for (Method m : clazz.getDeclaredMethods()) {
           Class<?>[] params = m.getParameterTypes();
           
           if (params.length == 1 || params.length == 2)
           {
             if (EntityClass != null && EntityClass.isAssignableFrom(params[0]))
             {
               if (params.length != 2 || params[1] == long.class)
               {
                 if (m.getReturnType() == void.class) {
                   
                   worldRemoveEntity = m;
                   worldRemoveEntity.setAccessible(true);
                   log("[AntiBot] Auto-mapped removeEntity -> " + clazz.getName() + "." + m.getName() + "." + m.getName()); return;
                 }  }  }  } 
         } 
       } 
     } catch (Throwable t) {
       log("[-] Failed to auto-map removeEntity: " + t.getMessage());
     } 
   }
   
   public static void invokeWorldRemove(Object world, Object entity, long reason) {
     if (worldRemoveEntity == null || entity == null || world == null)
       return;  try {
       Class<?>[] params = worldRemoveEntity.getParameterTypes();
       if (params.length == 1) {
         worldRemoveEntity.invoke(world, new Object[] { entity });
       } else if (params.length == 2) {
         worldRemoveEntity.invoke(world, new Object[] { entity, Long.valueOf(reason) });
       } 
     } catch (Throwable t) {
       log("[-] invokeWorldRemove failed: " + t.getMessage());
     } 
   }
   
   public static void callOnCriticalHit(Object targetEntity) {
     try {
       Object player = Entity.getThePlayer();
       if (player == null || targetEntity == null)
         return; 
       Method found = null;
       for (Method m : player.getClass().getDeclaredMethods()) {
         if (m.getParameterCount() == 1 && m
           .getParameterTypes()[0].isAssignableFrom(targetEntity.getClass()) && m
           .getReturnType() == void.class) {
           found = m;
           
           break;
         } 
       } 
       if (found != null) {
         found.setAccessible(true);
         found.invoke(player, new Object[] { targetEntity });
       } else {
         System.out.println("onCriticalHit method not found!");
       } 
     } catch (Throwable t) {
       t.printStackTrace();
     } 
   }
 
 
   
   public static void World() {
     if (World != null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (List.class.isAssignableFrom(
           Reflector.getFieldType(clazz, List.class))) {
         
         World = clazz;
         log("[+] World class found: " + clazz.getName());
         return;
       } 
     } 
     log("[-] Error -> World class not found!");
   }
   
   public static void getChunkFromChunkCoords() {
     if (getChunkFromChunkCoords != null || World == null || Chunk == null)
       return;  getChunkFromChunkCoords = findMethod(World, 1, Chunk, new Class[] { int.class, int.class });
     if (getChunkFromChunkCoords != null) {
       log("[+] getChunkFromChunkCoords method found: " + getChunkFromChunkCoords.getName());
     } else {
       log("[-] Error -> getChunkFromChunkCoords not found!");
     } 
   }
   public static void Chunk() {
     if (Chunk != null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Reflector.hasStaticMethod(clazz, 1, null, new Class[] { int.class, int.class, int.class })) {
         Chunk = clazz;
         log("[+] Chunk class found: " + clazz.getName());
         return;
       } 
     } 
     log("[-] Error -> Chunk class not found!");
   }
   
   public static void getBlock() {
     if (getBlock != null || Chunk == null || Block == null)
       return;  getBlock = findMethod(Chunk, 1, Block, new Class[] { int.class, int.class, int.class });
     if (getBlock != null) {
       log("[+] getBlock method found: " + getBlock.getName());
     } else {
       log("[-] Error -> getBlock not found!");
     } 
   }
   public static void Block() {
     if (Block != null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Reflector.hasStaticMethod(clazz, 1, int.class, new Class[] { clazz })) {
         Block = clazz;
         log("[+] Block class found: " + clazz.getName());
         return;
       } 
     } 
     log("[-] Error -> Block class not found!");
   }
   
   public static void getIdFromBlock() {
     if (getIdFromBlock != null || Block == null)
       return;  getIdFromBlock = findMethod(Block, 9, int.class, new Class[] { Block });
     if (getIdFromBlock != null) {
       log("[+] getIdFromBlock method found: " + getIdFromBlock.getName());
     } else {
       log("[-] Error -> getIdFromBlock not found!");
     } 
   }
   public static void BlockPos() {
     if (BlockPos != null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Reflector.hasConstructor(clazz, new Class[] { int.class, int.class, int.class })) {
         BlockPos = clazz;
         log("[+] BlockPos class found: " + clazz.getName());
         return;
       } 
     } 
     log("[-] Error -> BlockPos class not found!");
   }
 
 
   
   public static void mapCloseScreen() {
     try {
       Object mc = theMinecraft.get((Object)null);
       Class<?> mcClass = mc.getClass();
       
       for (Method m : mcClass.getDeclaredMethods()) {
         Class<?>[] params = m.getParameterTypes();
 
         
         if (params.length == 0 && m.getReturnType() == void.class) {
           closeScreenMethod = m;
           m.setAccessible(true);
           log("[+] Mapped closeCurrentScreen -> " + m.getName());
           
           return;
         } 
         
         if (params.length == 1 && !params[0].isPrimitive()) {
           closeScreenMethod = m;
           m.setAccessible(true);
           log("[+] Mapped closeCurrentScreen (1-param) -> " + m.getName());
           
           return;
         } 
       } 
       log("[-] closeCurrentScreen not found!");
     } catch (Throwable t) {
       log("[-] mapCloseScreen error: " + t);
     } 
   }
 
 
 
 
   
   public static int getBlockId(Object blockPos) {
     try {
       if (m_getBlockId == null) {
         for (Method m : World.getDeclaredMethods()) {
           
           if (m.getReturnType() == int.class && m
             .getParameterCount() == 1 && c_BlockPos
             .isAssignableFrom(m.getParameterTypes()[0])) {
             m.setAccessible(true);
             m_getBlockId = m;
             break;
           } 
         } 
       }
       if (m_getBlockId != null) {
         return ((Integer)m_getBlockId.invoke(Entity.getTheWorld(), new Object[] { blockPos })).intValue();
       }
     } catch (Throwable t) {
       log("[-] getBlockId error: " + t);
     } 
     return -1;
   }
 
 
   
   public static void findChatMessageClass() {
     Class<?> bestClass = null;
     int bestScore = Integer.MIN_VALUE;
     
     List<Class<?>> classes = Reflector.getLoadedClasses();
     if (classes == null || classes.isEmpty()) {
       log("No loaded classes found.");
       
       return;
     } 
     for (Class<?> clazz : classes) {
       int score = 0;
       
       Field[] fields = clazz.getDeclaredFields();
       Method[] methods = clazz.getDeclaredMethods();
       Constructor[] arrayOfConstructor = (Constructor[])clazz.getDeclaredConstructors();
 
       
       int stringFieldCount = 0;
       for (Field f : fields) {
         if (f.getType() == String.class) stringFieldCount++; 
       } 
       if (stringFieldCount == 1) { score += 60; }
       else if (stringFieldCount > 1) { score += 30; }
 
       
       if (fields.length <= 3) score += 20;
 
       
       if (methods.length >= 3 && methods.length <= 6) score += 20;
 
       
       if (arrayOfConstructor.length == 1 || arrayOfConstructor.length == 2) score += 20;
 
       
       Class<?> superClass = clazz.getSuperclass();
       if (superClass != null && superClass == Object.class) score += 20;
 
       
       boolean hasStringField = false;
       for (Field f : fields) {
         if (f.getType() == String.class) {
           hasStringField = true;
           break;
         } 
       } 
       if (hasStringField) score += 100;
 
       
       boolean hasStringConstructor = false;
       for (Constructor<?> c : arrayOfConstructor) {
         Class<?>[] params = c.getParameterTypes();
         if (params.length == 1 && params[0] == String.class) {
           hasStringConstructor = true;
           break;
         } 
       } 
       if (hasStringConstructor) score += 50;
 
       
       boolean hasVoidSingleStringMethod = false;
       for (Method m : methods) {
         if (m.getReturnType() == void.class) {
           Class<?>[] params = m.getParameterTypes();
           if (params.length == 1 && params[0] == String.class) {
             hasVoidSingleStringMethod = true;
             break;
           } 
         } 
       } 
       if (hasVoidSingleStringMethod) score += 40;
 
       
       if (score > bestScore) {
         bestScore = score;
         bestClass = clazz;
       } 
     } 
     
     if (bestClass != null) {
       chatMessageClass = bestClass;
       log("Selected chat message class: " + chatMessageClass.getName() + " with score: " + bestScore);
 
       
       try {
         for (Constructor<?> cons : chatMessageClass.getDeclaredConstructors()) {
           Class<?>[] params = cons.getParameterTypes();
           if (params.length == 1 && params[0] == String.class) {
             cons.setAccessible(true);
             chatMessageConstructor = cons;
             
             break;
           } 
         } 
         
         for (Method m : chatMessageClass.getDeclaredMethods()) {
           if (m.getReturnType() == String.class && m.getParameterCount() == 0) {
             m.setAccessible(true);
             getMessageMethod = m;
             break;
           } 
         } 
       } catch (Exception e) {
         log("Constructor or method finding error: " + e.getMessage());
       } 
     } else {
       log("No suitable chat message class found.");
     } 
   }
 
 
   
   public static Constructor<?> getConstructorSafe(Class<?> clazz, Class<?>... params) {
     try {
       Constructor<?> ctor = clazz.getDeclaredConstructor(params);
       ctor.setAccessible(true);
       return ctor;
     } catch (Exception e) {
       return null;
     } 
   }
 
 
 
 
 
 
   
   public static void mapCR_D() {
     if (c_CRD != null)
       return; 
     try {
       for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> c = iterator.next();
         if (c.isInterface() || Modifier.isAbstract(c.getModifiers()))
           continue;  String name = c.getName().toLowerCase();
 
         
         Field[] fields = c.getDeclaredFields();
         if (fields.length != 4)
           continue; 
         long intCount = Arrays.<Field>stream(fields).filter(f -> (f.getType() == int.class)).count();
         long crnCount = Arrays.<Field>stream(fields).filter(f -> f.getType().getName().equals("cr.n")).count();
         if (intCount != 2L || crnCount != 2L) {
           continue;
         }
 
 
         
         Constructor<?> ctor = Arrays.<Constructor>stream((Constructor[])c.getDeclaredConstructors()).filter(ct -> (ct.getParameterCount() == 2)).filter(ct -> (ct.getParameterTypes()[0] == int[].class && ct.getParameterTypes()[1] == int.class)).findFirst().orElse(null);
         if (ctor == null) {
           continue;
         }
         Method setArr = null, getInt = null;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getParameterCount() == 1 && m.getParameterTypes()[0] == int[].class && m.getReturnType() == void.class) {
             setArr = m;
           }
           if (m.getParameterCount() == 0 && m.getReturnType() == int.class) {
             getInt = m;
           }
         } 
         if (setArr == null || getInt == null) {
           continue;
         }
         c_CRD = c;
         c_CRD_ctor = ctor; ctor.setAccessible(true);
         c_CRD_setArray = setArr; setArr.setAccessible(true);
         c_CRD_getInt = getInt; getInt.setAccessible(true);
 
         
         for (Field f : fields) f.setAccessible(true); 
         c_CRD_fieldA = Arrays.<Field>stream(fields).filter(f -> (f.getType() == int.class && !Modifier.isFinal(f.getModifiers()))).findFirst().orElse(null);
         c_CRD_fieldD = Arrays.<Field>stream(fields).filter(f -> (f.getType() == int.class && Modifier.isFinal(f.getModifiers()))).findFirst().orElse(null);
         c_CRD_fieldB = Arrays.<Field>stream(fields).filter(f -> f.getType().getName().equals("cr.n")).findFirst().orElse(null);
         c_CRD_fieldC = Arrays.<Field>stream(fields).filter(f -> f.getType().getName().equals("cr.n")).skip(1L).findFirst().orElse(null);
         
         log("[+] Mapped CR.D -> " + c.getName());
         return; }
       
       log("[-] CR.D bulunamadı!");
     } catch (Throwable t) {
       log("[-] mapCR_D error: " + t);
     } 
   }
 
 
 
   
   public static void mapPacketListener() {
     if (c_PacketListener != null)
       return; 
     try {
       for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> c = iterator.next();
         if (!c.isInterface())
           continue;  Method[] methods = c.getDeclaredMethods();
         if (methods.length == 0) {
           continue;
         }
         boolean found = Arrays.<Method>stream(methods).anyMatch(m -> {
               Class<?>[] p = m.getParameterTypes();
               return (p.length == 1 && PacketClass != null && PacketClass.isAssignableFrom(p[0]));
             });
         
         if (found) {
           c_PacketListener = c;
           log("[+] Mapped PacketListener -> " + c.getName());
           return;
         }  }
       
       log("[-] PacketListener bulunamadı!");
     } catch (Throwable t) {
       log("[-] mapPacketListener error: " + t);
     } 
   }
 
 
 
 
 
   
   public static void mapCPacketKeepAlive() {
     if (CPacketKeepAlive != null)
       return; 
     try {
       for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> c = iterator.next();
         if ((PacketClass != null && !PacketClass.isAssignableFrom(c)) || 
           c.isInterface() || Modifier.isAbstract(c.getModifiers())) {
           continue;
         }
 
 
         
         Field keyField = Arrays.<Field>stream(c.getDeclaredFields()).filter(f -> (f.getType() == long.class && !Modifier.isStatic(f.getModifiers()))).findFirst().orElse(null);
         if (keyField == null) {
           continue;
         }
 
 
         
         Constructor<?> noArgCtor = Arrays.<Constructor>stream((Constructor[])c.getDeclaredConstructors()).filter(ct -> (ct.getParameterCount() == 0)).findFirst().orElse(null);
         if (noArgCtor == null) {
           continue;
         }
         Method read = null, write = null, process = null;
         for (Method m : c.getDeclaredMethods()) {
           Class<?>[] p = m.getParameterTypes();
           if (p.length == 1 && PacketBufferClass != null && p[0] == PacketBufferClass && 
             m.getReturnType() == void.class) {
             if (read == null) { read = m; }
             else if (write == null) { write = m; }
           
           }
           if (p.length == 1 && c_PacketListener != null && c_PacketListener.isAssignableFrom(p[0])) {
             process = m;
           }
         } 
         if (read == null || write == null || process == null) {
           continue;
         }
         CPacketKeepAlive = c;
         CPacketKeepAlive_key = keyField; keyField.setAccessible(true);
         CPacketKeepAlive_ctor = noArgCtor; noArgCtor.setAccessible(true);
         CPacketKeepAlive_read = read; read.setAccessible(true);
         CPacketKeepAlive_write = write; write.setAccessible(true);
         CPacketKeepAlive_process = process; process.setAccessible(true);
         
         log("[+] Mapped CPacketKeepAlive -> " + c.getName());
         return; }
       
       log("[-] CPacketKeepAlive bulunamadı!");
     } catch (Throwable t) {
       log("[-] mapCPacketKeepAlive error: " + t);
     } 
   }
   
   public static void GuiScreenMethods() {
     if (GuiScreen != null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (Modifier.isAbstract(clazz.getModifiers()) && clazz.getSuperclass() != null && (clazz.getInterfaces()).length == 1) {
         int fieldCount = 0, listFieldCount = 0, publicIntFieldCount = 0;
         boolean hasFontRenderer = false, hasMinecraft = false, hasSetString = false, hasSplitter = false;
         for (Field field : clazz.getDeclaredFields()) {
           int mods = field.getModifiers();
           if (Modifier.isProtected(mods) || Modifier.isPublic(mods)) {
             fieldCount++;
             if (List.class.isAssignableFrom(field.getType())) listFieldCount++; 
             if (field.getType().equals(FontRenderer)) hasFontRenderer = true; 
             if (field.getType().equals(Minecraft)) hasMinecraft = true; 
           } 
           if (Modifier.isPrivate(mods) && Modifier.isStatic(mods) && Modifier.isFinal(mods) && field
             .getType().equals(Set.class) && field.getGenericType().toString().contains("java.lang.String")) {
             hasSetString = true;
           }
           if (Modifier.isPrivate(mods) && Modifier.isStatic(mods) && Modifier.isFinal(mods) && field
             .getType().getName().contains("Splitter")) {
             hasSplitter = true;
           }
           if (Modifier.isPublic(mods) && field.getType() == int.class) publicIntFieldCount++; 
         } 
         if (fieldCount > 2 && listFieldCount >= 2 && hasFontRenderer && hasMinecraft && hasSetString && hasSplitter && publicIntFieldCount >= 2) {
           GuiScreen = clazz;
           mouseClicked = findMethod(GuiScreen, 4, void.class, new Class[] { int.class, int.class, int.class });
           keyTyped = findMethod(GuiScreen, 4, void.class, new Class[] { char.class, int.class });
           mouseReleased = findMethod(GuiScreen, 4, void.class, new Class[] { int.class, int.class, int.class });
           drawScreen = findMethod(GuiScreen, 1, void.class, new Class[] { int.class, int.class, float.class });
           if (mouseClicked == null) log("[-] Error -> mouseClicked not found!"); 
           if (keyTyped == null) log("[-] Error -> keyTyped not found!"); 
           if (mouseReleased == null) log("[-] Error -> mouseReleased not found!"); 
           if (drawScreen == null) log("[-] Error -> drawScreen not found!"); 
           return;
         } 
       } 
     } 
     log("[-] Error -> GuiScreen not found!");
   }
   
   public static void displayGuiScreen() {
     if (displayGuiScreen != null || GuiScreen == null || Minecraft == null)
       return;  displayGuiScreen = findMethod(Minecraft, 1, void.class, new Class[] { GuiScreen });
     if (displayGuiScreen == null) {
       log("[-] Error -> displayGuiScreen not found!");
     }
   }
   
   public static void rectMethods() {
     if (Gui == null && GuiScreen != null) Gui = GuiScreen.getSuperclass(); 
     if (Gui == null) {
       log("[-] Error -> Gui class not found!");
       return;
     } 
     drawRect = findMethod(Gui, 9, void.class, new Class[] { int.class, int.class, int.class, int.class, int.class });
     drawModalRectWithCustomSizedTexture = findMethod(Gui, 9, void.class, new Class[] { int.class, int.class, float.class, float.class, int.class, int.class, float.class, float.class });
     
     drawScaledCustomSizeModalRect = findMethod(Gui, 9, void.class, new Class[] { float.class, float.class, float.class, float.class, float.class, float.class, float.class, float.class, float.class, float.class });
     
     if (drawRect == null) log("[-] Error -> drawRect not found!"); 
     if (drawModalRectWithCustomSizedTexture == null)
       log("[-] Error -> drawModalRectWithCustomSizedTexture not found!"); 
     if (drawScaledCustomSizeModalRect == null) log("[-] Error -> drawScaledCustomSizeModalRect not found!"); 
   }
   
   public static void currentScreen() {
     if (currentScreen != null || Minecraft == null)
       return;  currentScreen = findField(Minecraft, GuiScreen, 1);
     if (currentScreen == null) {
       log("[-] Error -> currentScreen not found!");
     }
   }
   
   public static void DynamicTexture() {
     if (DynamicTexture != null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       boolean hasBufferedImageCtor = false, hasIntIntCtor = false;
       for (Constructor<?> ctor : clazz.getDeclaredConstructors()) {
         Class<?>[] p = ctor.getParameterTypes();
         if (p.length == 1 && p[0] == BufferedImage.class) hasBufferedImageCtor = true; 
         if (p.length == 2 && p[0] == int.class && p[1] == int.class) hasIntIntCtor = true; 
       } 
       if (hasBufferedImageCtor && hasIntIntCtor) {
         int intCount = 0, boolCount = 0;
         for (Field f : clazz.getDeclaredFields()) {
           if (f.getType() == int.class) intCount++; 
           if (f.getType() == boolean.class) boolCount++; 
         } 
         if (intCount >= 3 && boolCount >= 1) {
           DynamicTexture = clazz;
           return;
         } 
       } 
     } 
     log("[-] Error -> DynamicTexture not found!");
   }
   
   public static void AbstractTexture() {
     if (AbstractTexture != null || DynamicTexture == null)
       return;  AbstractTexture = DynamicTexture.getSuperclass();
     if (AbstractTexture != null) {
       getGlTextureId = findMethod(AbstractTexture, 1, int.class, new Class[0]);
       if (getGlTextureId == null) {
         log("[-] Error -> getGlTextureId not found!");
       }
     } else {
       log("[-] Error -> AbstractTexture not found!");
     } 
   }
   
   public static void mapHurtTime() {
     try {
       Class<?> entityClass = EntityClass;
       if (entityClass == null) {
         log("[-] Entity class bulunamadı!");
         
         return;
       } 
       Object player = Entity.getThePlayer();
       if (player == null) {
         log("[-] Player instance null, mapping yapılamıyor!");
         
         return;
       } 
       for (Field f : entityClass.getDeclaredFields()) {
         if (f.getType() == int.class) {
           f.setAccessible(true);
 
           
           try {
             int before = f.getInt(player);
 
             
             if (before >= 0 && before <= 20) {
 
 
 
               
               f.setInt(player, 7);
               int after = f.getInt(player);
 
               
               if (after == 7) {
                 
                 f.setInt(player, before);
                 hurtTimeField = f;
                 log("[+] Mapped hurtTime field: " + f.getName());
                 return;
               } 
             } 
           } catch (Throwable throwable) {}
         } 
       } 
 
       
       log("[-] hurtTime alanı bulunamadı!");
     }
     catch (Throwable t) {
       log("[-] mapHurtTime error: " + t);
     } 
   }
 
 
 
 
 
   
   public static void mapBlockPos() {
     if (c_BlockPos != null)
       return; 
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (c.isInterface() || Modifier.isAbstract(c.getModifiers()))
           continue; 
         Constructor<?> int3Ctor = null, double3Ctor = null;
         Method addInt3 = null, addDouble3 = null, toLong = null, fromLong = null;
 
         
         for (Constructor<?> ctor : c.getDeclaredConstructors()) {
           Class<?>[] p = ctor.getParameterTypes();
           if (p.length == 3 && p[0] == int.class && p[1] == int.class && p[2] == int.class) {
             int3Ctor = ctor;
           }
           if (p.length == 3 && p[0] == double.class && p[1] == double.class && p[2] == double.class) {
             double3Ctor = ctor;
           }
         } 
         
         if (int3Ctor == null || double3Ctor == null) {
           continue;
         }
         for (Method m : c.getDeclaredMethods()) {
           Class<?>[] p = m.getParameterTypes();
           
           if (p.length == 3 && p[0] == int.class && p[1] == int.class && p[2] == int.class && m
             .getReturnType() == c) {
             addInt3 = m;
           }
           if (p.length == 3 && p[0] == double.class && p[1] == double.class && p[2] == double.class && m
             .getReturnType() == c) {
             addDouble3 = m;
           }
           if (p.length == 0 && m.getReturnType() == long.class) {
             toLong = m;
           }
           if (p.length == 1 && p[0] == long.class && m.getReturnType() == c) {
             fromLong = m;
           }
         } 
         
         if (addInt3 != null && addDouble3 != null && toLong != null && fromLong != null) {
           
           c_BlockPos = c;
           
           BlockPos_int3_ctor = int3Ctor; int3Ctor.setAccessible(true);
           BlockPos_double3_ctor = double3Ctor; double3Ctor.setAccessible(true);
           BlockPos_addInt3 = addInt3; addInt3.setAccessible(true);
           BlockPos_addDouble3 = addDouble3; addDouble3.setAccessible(true);
           BlockPos_toLong = toLong; toLong.setAccessible(true);
           BlockPos_fromLong = fromLong; fromLong.setAccessible(true);
           
           log("[+] Mapped BlockPos -> " + c.getName());
           return;
         } 
       } 
       log("[-] BlockPos bulunamadı!");
     } catch (Throwable t) {
       log("[-] mapBlockPos error: " + t);
     } 
   }
 
 
   
   public static void mapBlockBedAndAir18() {
     if (BlockBed != null && BlockAir != null)
       return;  try {
       ensureWorldChunkBlockMapped();
       
       Object world = Entity.getTheWorld();
       Object player = Entity.getThePlayer();
 
       
       if (world != null && player != null) {
         Map<Integer, Class<?>> live = scanNearbyIdToClass(world, 
             Entity.getPosX(player), Entity.getPosY(player), Entity.getPosZ(player), 10);
         if (BlockAir == null && live.containsKey(Integer.valueOf(0))) {
           BlockAir = live.get(Integer.valueOf(0));
           log("[+] BlockAir (live): " + BlockAir.getName());
         } 
         if (BlockBed == null && live.containsKey(Integer.valueOf(26))) {
           BlockBed = live.get(Integer.valueOf(26));
           log("[+] BlockBed (live): " + BlockBed.getName());
         } 
       } 
 
       
       if (BlockAir == null || BlockBed == null) {
         for (Class<?> holder : findBlockHolderClasses()) {
           for (Field f : holder.getDeclaredFields()) {
             if (Modifier.isStatic(f.getModifiers()))
             { f.setAccessible(true);
               Object val = f.get((Object)null);
               if (val != null && (c_Block == null || c_Block.isInstance(val)))
               { int id = safeGetIdFromBlock(val);
                 if (id == 0 && BlockAir == null) {
                   BlockAir = val.getClass();
                   log("[+] BlockAir (registry): " + BlockAir.getName());
                 } 
                 if (id == 26 && BlockBed == null) {
                   BlockBed = val.getClass();
                   log("[+] BlockBed (registry): " + BlockBed.getName());
                 } 
                 if (BlockAir != null && BlockBed != null)
                   break;  }  } 
           }  if (BlockAir != null && BlockBed != null) {
             break;
           }
         } 
       }
       if (BlockAir == null || BlockBed == null) {
         for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
           if (c.isInterface() || c.isEnum() || Modifier.isAbstract(c.getModifiers()) || (
             c_Block != null && !c_Block.isAssignableFrom(c)))
             continue; 
           if (BlockAir == null && looksLikeAir(c)) {
             BlockAir = c;
             log("[+] BlockAir (heuristic): " + BlockAir.getName());
           } 
           if (BlockBed == null && looksLikeBed(c)) {
             BlockBed = c;
             log("[+] BlockBed (heuristic): " + BlockBed.getName());
           } 
           if (BlockAir != null && BlockBed != null) {
             break;
           }
         } 
       }
       if (world != null && (BlockAir == null || BlockBed == null)) {
         Map<Integer, Class<?>> wide = scanNearbyIdToClass(world, 0.0D, 64.0D, 0.0D, 128);
         if (BlockAir == null && wide.containsKey(Integer.valueOf(0))) {
           BlockAir = wide.get(Integer.valueOf(0));
           log("[+] BlockAir (wide): " + BlockAir.getName());
         } 
         if (BlockBed == null && wide.containsKey(Integer.valueOf(26))) {
           BlockBed = wide.get(Integer.valueOf(26));
           log("[+] BlockBed (wide): " + BlockBed.getName());
         } 
       } 
       
       if (BlockAir == null) log("[-] BlockAir not found"); 
       if (BlockBed == null) log("[-] BlockBed not found");
     
     } catch (Throwable t) {
       log("[-] mapBlockBedAndAir18 error: " + t);
     } 
   }
 
   
   private static void ensureWorldChunkBlockMapped() throws Exception {
     if (c_World != null && c_Block != null && c_BlockPos != null && (m_world_getBlockState != null || (c_Chunk != null && m_getChunk != null && m_getBlock != null)) && m_getIdFromBlock != null) {
       return;
     }
 
     
     try { if (World != null) c_World = World;  } catch (Throwable throwable) {} 
     try { if (Block != null) c_Block = Block;  } catch (Throwable throwable) {} 
     try { if (Chunk != null) c_Chunk = Chunk;  } catch (Throwable throwable) {} 
     try { if (BlockPos != null) c_BlockPos = BlockPos;  } catch (Throwable throwable) {} 
     try { if (getChunkFromChunkCoords != null) m_getChunk = getChunkFromChunkCoords;  } catch (Throwable throwable) {} 
     try { if (getBlockFromChunk != null) m_getBlock = getBlockFromChunk;  } catch (Throwable throwable) {} 
     try { if (getIdFromBlock != null) m_getIdFromBlock = getIdFromBlock;  } catch (Throwable throwable) {}
 
     
     if (c_World == null || (m_world_getBlockState == null && m_getChunk == null)) {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (c.isInterface() || c.isEnum() || Modifier.isAbstract(c.getModifiers())) {
           continue;
         }
         Method candidateGetChunk = null, candidateGetBlockState = null;
         Class<?> foundChunk = null, foundIState = null, foundBlockPos = c_BlockPos;
         
         for (Method m : c.getDeclaredMethods()) {
           Class<?>[] p = m.getParameterTypes();
           if (p.length == 2 && p[0] == int.class && p[1] == int.class && !m.getReturnType().isPrimitive()) {
             candidateGetChunk = m; foundChunk = m.getReturnType();
           } else if (p.length == 1 && !p[0].isPrimitive() && !m.getReturnType().isPrimitive()) {
             
             if (foundBlockPos == null)
             {
               if (looksLikeBlockPos(p[0])) foundBlockPos = p[0]; 
             }
             if (foundBlockPos != null && p[0] == foundBlockPos) {
               candidateGetBlockState = m; foundIState = m.getReturnType();
             } 
           } 
         } 
 
         
         if (candidateGetChunk != null || candidateGetBlockState != null) {
           c_World = c;
           if (candidateGetChunk != null) {
             candidateGetChunk.setAccessible(true);
             m_getChunk = candidateGetChunk;
             c_Chunk = foundChunk;
             log("[+] World.getChunkFromChunkCoords -> " + c_World.getName() + "." + m_getChunk.getName());
           } 
           if (candidateGetBlockState != null) {
             candidateGetBlockState.setAccessible(true);
             m_world_getBlockState = candidateGetBlockState;
             c_IBlockState = foundIState;
             c_BlockPos = (foundBlockPos != null) ? foundBlockPos : c_BlockPos;
             log("[+] World.getBlockState -> " + c_World.getName() + "." + m_world_getBlockState.getName());
           } 
           
           break;
         } 
       } 
     }
     
     if (c_BlockPos == null) {
       for (Class<?> bp : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         try {
           Constructor<?> ct = bp.getDeclaredConstructor(new Class[] { int.class, int.class, int.class });
           c_BlockPos = bp;
           log("[+] BlockPos -> " + bp.getName());
           break;
         } catch (NoSuchMethodException noSuchMethodException) {}
       } 
     }
     if (c_BlockPos != null && ctor_BlockPos == null) {
       ctor_BlockPos = c_BlockPos.getDeclaredConstructor(new Class[] { int.class, int.class, int.class });
       ctor_BlockPos.setAccessible(true);
     } 
 
     
     if (c_IBlockState != null && m_state_getBlock == null) {
       for (Method m : c_IBlockState.getDeclaredMethods()) {
         if (m.getParameterCount() == 0 && !m.getReturnType().isPrimitive()) {
           
           m.setAccessible(true);
           m_state_getBlock = m;
           c_Block = m.getReturnType();
           log("[+] IBlockState#getBlock -> " + m_state_getBlock.getName());
           
           break;
         } 
       } 
     }
     
     if ((m_getBlock == null || c_Block == null) && c_Chunk != null) {
       for (Method m : c_Chunk.getDeclaredMethods()) {
         if (m.getParameterCount() == 3 && m
           .getParameterTypes()[0] == int.class && m
           .getParameterTypes()[1] == int.class && m
           .getParameterTypes()[2] == int.class && 
           !m.getReturnType().isPrimitive()) {
           m.setAccessible(true);
           m_getBlock = m;
           c_Block = m.getReturnType();
           log("[+] Chunk#getBlock -> " + m_getBlock.getName());
           
           break;
         } 
       } 
     }
     
     if (m_getIdFromBlock == null && c_Block != null) {
       for (Method m : c_Block.getDeclaredMethods()) {
         int md = m.getModifiers();
         if (Modifier.isStatic(md) && m
           .getParameterCount() == 1 && m
           .getParameterTypes()[0] == c_Block && m
           .getReturnType() == int.class) {
           m.setAccessible(true);
           m_getIdFromBlock = m;
           log("[+] Block.getIdFromBlock -> " + m_getIdFromBlock.getName());
           
           break;
         } 
       } 
     }
     
     try { if (World == null && c_World != null) World = c_World;  } catch (Throwable throwable) {} 
     try { if (Block == null && c_Block != null) Block = c_Block;  } catch (Throwable throwable) {} 
     try { if (Chunk == null && c_Chunk != null) Chunk = c_Chunk;  } catch (Throwable throwable) {} 
     try { if (BlockPos == null && c_BlockPos != null) BlockPos = c_BlockPos;  } catch (Throwable throwable) {} 
     try { if (getChunkFromChunkCoords == null && m_getChunk != null) getChunkFromChunkCoords = m_getChunk;  } catch (Throwable throwable) {} 
     try { if (getBlockFromChunk == null && m_getBlock != null) getBlockFromChunk = m_getBlock;  } catch (Throwable throwable) {} 
     try { if (getIdFromBlock == null && m_getIdFromBlock != null) getIdFromBlock = m_getIdFromBlock;  } catch (Throwable throwable) {}
     
     try { if (getBlockState == null && m_world_getBlockState != null) getBlockState = m_world_getBlockState;  } catch (Throwable throwable) {} 
     try { if (getBlockFromState == null && m_state_getBlock != null) getBlockFromState = m_state_getBlock;  } catch (Throwable throwable) {}
   }
 
   
   public static void mapFallDistance() {
     try {
       Class<?> entityClass = EntityClass;
       if (entityClass == null) {
         System.err.println("[Mapper] Entity class bulunamadı!");
         
         return;
       } 
       Object player = Entity.getThePlayer();
       if (player == null) {
         System.err.println("[Mapper] Oyuncu nesnesi bulunamadı, fallDistance maplenemedi!");
         
         return;
       } 
       
       for (Field f : entityClass.getDeclaredFields()) {
         if (f.getType() == float.class && 
           !Modifier.isStatic(f.getModifiers())) {
           
           f.setAccessible(true);
           
           try {
             float before = f.getFloat(player);
             
             float testValue = 1337.0F;
             f.setFloat(player, testValue);
             float after = f.getFloat(player);
             
             if (after == testValue) {
               
               fallDistanceField = f;
               
               f.setFloat(player, before);
               System.out.println("[Mapper] Found fallDistance field: " + f.getName());
               
               return;
             } 
             
             f.setFloat(player, before);
           } catch (Throwable throwable) {}
         } 
       } 
 
       
       if (fallDistanceField == null) {
         System.err.println("[Mapper] fallDistance alanı bulunamadı!");
       }
     }
     catch (Throwable t) {
       System.err.println("[Mapper] mapFallDistance error: " + t);
     } 
   }
 
 
   
   private static Map<Integer, Class<?>> scanNearbyIdToClass(Object world, double px, double py, double pz, int r) throws Exception {
     Map<Integer, Class<?>> map = new HashMap<>();
     for (int x = (int)px - r; x <= (int)px + r; x++) {
       for (int y = Math.max(1, (int)py - r); y <= Math.min(255, (int)py + r); y++) {
         for (int z = (int)pz - r; z <= (int)pz + r; z++) {
           Object block = getBlockAt(world, x, y, z);
           if (block != null) {
             int id = safeGetIdFromBlock(block);
             if (!map.containsKey(Integer.valueOf(id))) map.put(Integer.valueOf(id), block.getClass()); 
             if (map.containsKey(Integer.valueOf(0)) && map.containsKey(Integer.valueOf(26))) return map; 
           } 
         } 
       } 
     }  return map;
   }
   
   private static boolean looksLikeBlockPos(Class<?> c) {
     try {
       c.getDeclaredConstructor(new Class[] { int.class, int.class, int.class });
       
       int ints = 0;
       for (Field f : c.getDeclaredFields()) { if (f.getType() == int.class) ints++;  }
        return (ints >= 2);
     } catch (NoSuchMethodException e) {
       return false;
     } 
   }
 
   
   private static Object getBlockAt(Object world, int x, int y, int z) throws Exception {
     if (m_world_getBlockState != null && m_state_getBlock != null) {
       Object pos = ctor_BlockPos.newInstance(new Object[] { Integer.valueOf(x), Integer.valueOf(y), Integer.valueOf(z) });
       Object state = m_world_getBlockState.invoke(world, new Object[] { pos });
       if (state != null) return m_state_getBlock.invoke(state, new Object[0]);
     
     } 
     if (m_getChunk != null && m_getBlock != null) {
       Object chunk = m_getChunk.invoke(world, new Object[] { Integer.valueOf(x >> 4), Integer.valueOf(z >> 4) });
       if (chunk != null) return m_getBlock.invoke(chunk, new Object[] { Integer.valueOf(x & 0xF), Integer.valueOf(y), Integer.valueOf(z & 0xF) }); 
     } 
     return null;
   }
   
   private static int safeGetIdFromBlock(Object block) {
     try {
       return ((Integer)m_getIdFromBlock.invoke((Object)null, new Object[] { block })).intValue();
     } catch (Throwable t) {
       return -1;
     } 
   }
 
   
   private static Constructor<?> getCtorSafe(Class<?> c, Class<?>... params) {
     
     try { Constructor<?> k = c.getDeclaredConstructor(params);
       k.setAccessible(true);
       return k; }
     catch (Throwable ignored) { return null; }
   
   }
   private static Class<?>[] findBlockHolderClasses() {
     List<Class<?>> list = new ArrayList<>();
     for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (c.isInterface() || c.isEnum())
         continue;  int statBlocks = 0;
       for (Field f : c.getDeclaredFields()) {
         if (Modifier.isStatic(f.getModifiers()) && c_Block != null && f.getType() == c_Block) statBlocks++; 
       } 
       if (statBlocks >= 15) list.add(c); 
     } 
     return (Class[])list.<Class<?>[]>toArray((Class<?>[][])new Class[0]);
   }
   
   public static void mapC0EPacketClickWindow() {
     if (C0EPacketClickWindowClass != null)
       return; 
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if ((PacketClass != null && !PacketClass.isAssignableFrom(c)) || 
           c.isInterface() || Modifier.isAbstract(c.getModifiers())) {
           continue;
         }
         Field[] fields = c.getDeclaredFields();
         boolean has3Int = true;
         int intCount = 0;
         boolean hasShort = false;
         boolean hasItemStack = false;
         boolean hasClickType = false;
         
         for (Field f : fields) {
           if (!Modifier.isStatic(f.getModifiers())) {
             Class<?> ft = f.getType();
             if (ft == int.class) { intCount++; }
             else if (ft == short.class) { hasShort = true; }
             else if (ItemStackClassmanuel != null && ItemStackClassmanuel.isAssignableFrom(ft)) { hasItemStack = true; }
             else if (ft.isEnum()) { hasClickType = true; }
           
           } 
         }  if (intCount == 3 && hasShort && hasItemStack && hasClickType)
         {
           for (Constructor<?> ctor : c.getDeclaredConstructors()) {
             Class<?>[] p = ctor.getParameterTypes();
             if (p.length == 6 && p[0] == int.class && p[1] == int.class && p[2] == int.class && p[3]
 
 
               
               .isEnum() && ItemStackClassmanuel != null && ItemStackClassmanuel
               .isAssignableFrom(p[4]) && p[5] == short.class) {
               
               C0E_CTOR_FULL = ctor;
               C0EPacketClickWindowClass = c;
 
               
               List<Field> instFields = new ArrayList<>();
               for (Field f : fields) {
                 if (!Modifier.isStatic(f.getModifiers())) {
                   instFields.add(f);
                 }
               } 
               
               for (Field f : instFields) {
                 if (f.getType() == int.class) {
                   if (C0E_windowIdField == null) { C0E_windowIdField = f; continue; }
                    if (C0E_slotIdField == null) { C0E_slotIdField = f; continue; }
                    C0E_usedButtonField = f; continue;
                 }  if (f.getType() == short.class) {
                   C0E_actionNumberField = f; continue;
                 }  if (ItemStackClassmanuel != null && ItemStackClassmanuel.isAssignableFrom(f.getType())) {
                   C0E_clickedItemField = f; continue;
                 }  if (f.getType().isEnum()) {
                   C0E_modeField = f;
                 }
               } 
               
               System.out.println("[Mapper] C0EPacketClickWindow bulundu: " + c.getName());
               return;
             } 
           } 
         }
       } 
     } catch (Throwable t) {
       t.printStackTrace();
     } 
   }
   
   private static boolean looksLikeAir(Class<?> c) {
     String n = c.getSimpleName().toLowerCase();
     if (n.contains("air")) return true; 
     int bools = 0;
     for (Field f : c.getDeclaredFields()) { if (f.getType() == boolean.class) bools++;  }
      return (bools == 0);
   }
   
   private static boolean looksLikeBed(Class<?> c) {
     String n = c.getSimpleName().toLowerCase();
     if (n.contains("bed")) return true; 
     int bools = 0;
     for (Field f : c.getDeclaredFields()) { if (f.getType() == boolean.class) bools++;  }
      return (bools >= 1);
   }
 
   
   public static void mapNetworkManager() {
     try {
       if (getNetworkManagerMethod == null && NetHandlerPlayClient != null && NetworkManager != null) {
         for (Method m : NetHandlerPlayClient.getDeclaredMethods()) {
           if (m.getParameterCount() == 0 && m.getReturnType() == NetworkManager) {
             getNetworkManagerMethod = m;
             getNetworkManagerMethod.setAccessible(true);
             log("[Mapper] getNetworkManager mapped -> " + m.getName());
             
             break;
           } 
         } 
       }
       
       if (closeChannelMethod == null && NetworkManager != null && IChatComponent != null) {
         for (Method m : NetworkManager.getDeclaredMethods()) {
           if (m.getReturnType() == void.class && m
             .getParameterCount() == 1 && IChatComponent
             .isAssignableFrom(m.getParameterTypes()[0])) {
             closeChannelMethod = m;
             closeChannelMethod.setAccessible(true);
             log("[Mapper] closeChannel mapped -> " + m.getName());
             break;
           } 
         } 
       }
     } catch (Throwable t) {
       log("[-] mapNetworkManager error: " + t.getMessage());
     } 
   }
 
 
   
   public static void mapEntityCreature() {
     if (EntityCreature != null) {
       return;
     }
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         
         if (EntityLivingBase != null && (
           c == EntityLivingBase || 
           !EntityLivingBase.isAssignableFrom(c))) {
           continue;
         }
         
         if (c.isInterface() || Modifier.isAbstract(c.getModifiers()))
           continue; 
         Field[] fields = c.getDeclaredFields();
         Method[] methods = c.getDeclaredMethods();
 
         
         int blockPosCount = 0;
         int floatCount = 0;
         boolean hasStaticFinalAttributeModifier = false;
         
         for (Field f : fields) {
           if (Modifier.isStatic(f.getModifiers()) && Modifier.isFinal(f.getModifiers()) && f
             .getType().getSimpleName().toLowerCase().contains("attributemodifier")) {
             hasStaticFinalAttributeModifier = true;
           }
           if (f.getType().getSimpleName().toLowerCase().contains("blockpos")) blockPosCount++; 
           if (f.getType() == float.class) floatCount++;
         
         } 
         if (blockPosCount < 1 || floatCount < 1 || !hasStaticFinalAttributeModifier) {
           continue;
         }
         
         boolean hasGetBlockPathWeight = false;
         boolean hasSetHomePosAndDistance = false;
         boolean hasHasHome = false;
         boolean hasUpdateLeashedState = false;
         
         for (Method m : methods) {
           Class<?>[] params = m.getParameterTypes();
           Class<?> ret = m.getReturnType();
 
           
           if (ret == float.class && params.length == 1 && params[0]
             .getSimpleName().toLowerCase().contains("blockpos")) {
             hasGetBlockPathWeight = true;
           }
 
           
           if (ret == void.class && params.length == 2 && params[0]
             .getSimpleName().toLowerCase().contains("blockpos") && params[1] == int.class)
           {
             hasSetHomePosAndDistance = true;
           }
 
           
           if (ret == boolean.class && params.length == 0) {
             hasHasHome = true;
           }
 
           
           if (ret == void.class && params.length == 0) {
             hasUpdateLeashedState = true;
           }
         } 
 
         
         if (hasGetBlockPathWeight && hasSetHomePosAndDistance && hasHasHome && hasUpdateLeashedState) {
           
           EntityCreature = c;
           log("[Mapper] EntityCreature found: " + c.getName());
           
           return;
         } 
       } 
       log("[Mapper] EntityCreature not found!");
     } catch (Throwable t) {
       log("[Mapper] Error in mapEntityCreature: " + t.getMessage());
     } 
   }
   
   public static void mapIAnimals() {
     if (IAnimals != null)
       return;  try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (!c.isInterface() || (
           c.getDeclaredMethods()).length > 0 || (
           c.getDeclaredFields()).length > 0)
           continue;  Package pkg = c.getPackage();
         if (pkg == null || !pkg.getName().toLowerCase().contains("entity"))
           continue;  boolean implementedByEntityCreature = false;
         if (EntityCreature != null) {
           for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
             if (EntityCreature.isAssignableFrom(clazz) && 
               Arrays.<Class<?>>asList(clazz.getInterfaces()).contains(c)) {
               implementedByEntityCreature = true;
               break;
             } 
           } 
         }
         if (!implementedByEntityCreature)
           continue;  IAnimals = c;
         log("[+] IAnimals found: " + c.getName());
         return;
       } 
       log("[-] IAnimals not found (pattern scan failed)");
     } catch (Throwable t) {
       log("[-] Error in mapIAnimals: " + t.getMessage());
     } 
   }
 
   
   public static void mapEntityGolem() {
     if (EntityGolem != null)
       return; 
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         
         if (EntityCreature != null && !EntityCreature.isAssignableFrom(c)) {
           continue;
         }
         if (IAnimals != null) {
           boolean implementsIAnimals = false;
           for (Class<?> iface : c.getInterfaces()) {
             if (IAnimals.isAssignableFrom(iface) || iface == IAnimals) {
               implementsIAnimals = true;
               break;
             } 
           } 
           if (!implementsIAnimals) {
             continue;
           }
         } 
         boolean hasFallMethod = false;
         boolean hasTalkInterval = false;
         boolean hasCanDespawn = false;
         
         for (Method m : c.getDeclaredMethods()) {
           Class<?>[] params = m.getParameterTypes();
 
           
           if (params.length == 2 && params[0] == float.class && params[1] == float.class && m
 
             
             .getReturnType() == void.class) {
             hasFallMethod = true;
           }
 
           
           if (params.length == 0 && m
             .getReturnType() == int.class) {
             hasTalkInterval = true;
           }
 
           
           if (params.length == 0 && m
             .getReturnType() == boolean.class) {
             hasCanDespawn = true;
           }
         } 
 
         
         if (hasFallMethod && hasTalkInterval && hasCanDespawn) {
           EntityGolem = c;
           log("[+] EntityGolem found: " + c.getName());
           
           return;
         } 
       } 
       log("[-] EntityGolem not found (pattern scan failed)");
     } catch (Throwable t) {
       log("[-] Error in mapEntityGolem: " + t.getMessage());
     } 
   }
 
   
   public static void mapManuelsMob() {
     try {
       CraftRiseCaveSpiderClass = Class.forName("craftrise.sƊ");
       CraftRiseSpiderClass = Class.forName("craftrise.sÁ");
       CraftRisePigClass = Class.forName("craftrise.sΜ");
       CraftRiseSheepClass = Class.forName("craftrise.sӄ");
       CraftRiseCowClass = Class.forName("craftrise.sˀ");
       CraftRiseMooshroomClass = Class.forName("craftrise.sɸ");
       CraftRiseWolfClass = Class.forName("craftrise.sҭ");
       CraftRiseChickenClass = Class.forName("craftrise.sɾ");
       CraftRiseOcelotClass = Class.forName("craftrise.sȀ");
       CraftRiseRabbitClass = Class.forName("craftrise.sɻ");
       CraftRiseSilverfishClass = Class.forName("craftrise.sϑ");
       CraftRiseEndermiteClass = Class.forName("craftrise.sҏ");
       CraftRiseCreeperClass = Class.forName("craftrise.sȁ");
       CraftRiseEndermanClass = Class.forName("craftrise.sŦ");
       CraftRiseSnowmanClass = Class.forName("craftrise.sӮ");
       CraftRiseSkeletonClass = Class.forName("craftrise.sϣ");
       CraftRiseWitchClass = Class.forName("craftrise.sɿ");
       CraftRiseBlazeClass = Class.forName("craftrise.sԀ");
       CraftRisePigZombieClass = Class.forName("craftrise.sƫ");
       CraftRiseZombieClass = Class.forName("craftrise.sʙ");
       CraftRiseSlimeClass = Class.forName("craftrise.sх");
       CraftRiseMagmaCubeClass = Class.forName("craftrise.so");
       CraftRiseGiantZombieClass = Class.forName("craftrise.sɶ");
       CraftRiseGhastClass = Class.forName("craftrise.sŉ");
       CraftRiseSquidClass = Class.forName("craftrise.sе");
       CraftRiseVillagerClass = Class.forName("craftrise.sś");
       CraftRiseIronGolemClass = Class.forName("craftrise.sЮ");
       CraftRiseBatClass = Class.forName("craftrise.sã");
       CraftRiseGuardianClass = Class.forName("craftrise.sì");
       CraftRiseDragonClass = Class.forName("craftrise.sÚ");
       
       CraftRiseMobClasses.clear();
       Collections.addAll(CraftRiseMobClasses, new Class[0]);
     }
     catch (Exception e) {
       e.printStackTrace();
     } 
   }
 
 
   
   public static void mapS3DPacketDisplayScoreboard() {
     if (S3DPacketDisplayScoreboard != null)
       return; 
     try {
       for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (PacketClass != null && !PacketClass.isAssignableFrom(clazz)) {
           continue;
         }
         String className = clazz.getSimpleName().toLowerCase();
 
 
         
         boolean isScoreboardPacket = (className.contains("scoreboard") || className.contains("display") || className.contains("s3d") || className.contains("s3e"));
         
         Field intField = null, stringField = null, objField = null;
         Constructor<?> ctor2 = null;
         List<Field> intFields = new ArrayList<>();
         List<Field> stringFields = new ArrayList<>();
 
         
         for (Field f : clazz.getDeclaredFields()) {
           f.setAccessible(true);
           if (f.getType() == int.class) {
             intFields.add(f);
             if (intField == null) intField = f; 
           } else if (f.getType() == String.class) {
             stringFields.add(f);
             if (stringField == null) stringField = f; 
           } else if (f.getType() != null && !f.getType().isPrimitive() && 
             !f.getType().getName().startsWith("java.")) {
             
             objField = f;
           } 
         } 
 
         
         for (Constructor<?> ctor : clazz.getDeclaredConstructors()) {
           Class<?>[] p = ctor.getParameterTypes();
           
           if (p.length == 2 && p[0] == int.class) {
             ctor.setAccessible(true);
             ctor2 = ctor;
             
             break;
           } 
           if (p.length == 2 && p[0] == int.class && p[1] == String.class && ctor2 == null) {
             ctor.setAccessible(true);
             ctor2 = ctor;
           } 
         } 
 
         
         boolean isValid = false;
 
         
         if (intField != null && stringField != null && ctor2 != null) {
           isValid = true;
         
         }
         else if (intField != null && objField != null && ctor2 != null) {
           isValid = true;
           stringField = null;
         
         }
         else if (isScoreboardPacket && intField != null && ctor2 != null) {
           isValid = true;
         } 
         
         if (isValid) {
           S3DPacketDisplayScoreboard = clazz;
           S3D_positionField = intField;
           S3D_scoreNameField = stringField;
           S3D_CTOR_int_ScoreObjective = ctor2;
           
           log("[+] Mapped S3DPacketDisplayScoreboard -> " + clazz.getName());
           log("[+]   positionField: " + ((S3D_positionField != null) ? S3D_positionField.getName() : "null"));
           log("[+]   scoreNameField: " + ((S3D_scoreNameField != null) ? S3D_scoreNameField.getName() : "null"));
           return;
         } 
       } 
       log("[-] S3DPacketDisplayScoreboard not found!");
     } catch (Throwable t) {
       log("[-] Error mapping S3DPacketDisplayScoreboard: " + t);
       t.printStackTrace();
     } 
   }
   
   public static int getPosition(Object packet) {
     try {
       if (S3D_positionField != null) {
         return S3D_positionField.getInt(packet);
       }
     } catch (Throwable throwable) {}
     return -1;
   }
 
   
   public static void setPosition(Object packet, int pos) {
     try {
       if (S3D_positionField != null) {
         S3D_positionField.setInt(packet, pos);
       }
     } catch (Throwable throwable) {}
   }
 
   
   public static String getScoreName(Object packet) {
     try {
       if (S3D_scoreNameField != null) {
         return (String)S3D_scoreNameField.get(packet);
       }
     } catch (Throwable throwable) {}
     return null;
   }
 
   
   public static void setScoreName(Object packet, String name) {
     try {
       if (S3D_scoreNameField != null) {
         S3D_scoreNameField.set(packet, name);
       }
     } catch (Throwable throwable) {}
   }
 
   
   public static Object newDisplayScoreboard(int pos, Object scoreObjective) {
     try {
       if (S3D_CTOR_int_ScoreObjective != null) {
         return S3D_CTOR_int_ScoreObjective.newInstance(new Object[] { Integer.valueOf(pos), scoreObjective });
       }
     } catch (Throwable throwable) {}
     return null;
   }
 
 
 
   
   public static void mapCrsecondIconEnum() {
     List<Class<?>> classes = Main.getLoadedClasses();
 
     
     Set<String> must = new HashSet<>(Arrays.asList(new String[] { "BEDWARS", "BEDWARS_TEXT", "SKYWARS", "SURVIVAL", "SURVIVAL_GAMES", "ARCADE", "BUILD_BATTLE", "EGGWARS", "THE_PIT", "THE_BRDIGE", "MURDER", "UHC_RUN", "UHC_MEETUP", "SKYBLOCK", "FACTIONS", "REWARDER", "PIRATE", "PENGUIN", "SNOWMAN", "FOX", "ISLAND_TOPPER_STAR", "ISLAND_TOPPER_PAW", "ISLAND_TOPPER_EMOTE", "ISLAND_TOPPER_HEART", "ISLAND_TOPPER_LOL", "SLEEPER_RED", "SLEEPER_GREEN", "SLEEPER_BLUE", "SLEEPER_PINK", "SLEEPER_PURPLE", "SLEEPER_YELLOW", "COOL_ZOMBIE", "ASTRONOUT", "STRAWBERRY", "ACHIEVEMENT_STATUE", "ARENAPVP", "THE_KINGDOMS", "SURVIVAL_AMETIST" }));
 
 
 
 
 
 
 
     
     Class<?> best = null;
     int bestScore = -1;
     
     for (Class<?> c : classes) {
       try {
         if (!c.isEnum())
           continue;  Object[] consts = c.getEnumConstants();
         if (consts == null || consts.length < 10) {
           continue;
         }
         int hit = 0;
         for (Object e : consts) {
           String n = ((Enum)e).name();
           if (must.contains(n)) hit++; 
         } 
         int score = hit * 10;
 
         
         boolean hasValues = false, hasValueOf = false, hasDollarValues = false;
         try {
           c.getDeclaredMethod("values", new Class[0]);
           hasValues = true;
         } catch (Throwable throwable) {}
         try {
           c.getDeclaredMethod("valueOf", new Class[] { String.class });
           hasValueOf = true;
         } catch (Throwable throwable) {}
         for (Field f : c.getDeclaredFields()) {
           if (f.getName().equals("$VALUES")) { hasDollarValues = true; break; }
         
         }  if (hasValues) score += 2; 
         if (hasValueOf) score += 2; 
         if (hasDollarValues) score += 2;
 
         
         int floatCnt = 0, strCnt = 0, intBoxCnt = 0;
         for (Field f : c.getDeclaredFields()) {
           Class<?> t = f.getType();
           if (t == float.class) { floatCnt++; }
           else if (t == String.class) { strCnt++; }
           else if (t == Integer.class) { intBoxCnt++; }
         
         }  if (floatCnt >= 2) score += 4; 
         if (strCnt >= 1) score += 3; 
         if (intBoxCnt >= 1) score += 2;
 
         
         Method mWidth = null, mHeight = null, mName = null, mModel = null, mTexture = null;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getParameterCount() == 0) {
             Class<?> rt = m.getReturnType();
             String rname = rt.getName();
             
             if (rt == float.class) {
               if (mWidth == null) { mWidth = m; }
               else if (mHeight == null) { mHeight = m; } 
             } else if (rt == String.class && mName == null) {
               mName = m;
             } else if (rname.contains("craftrise") && mModel == null) {
               mModel = m;
             } else if (rname.contains("crsecond") && mTexture == null) {
               mTexture = m;
             } 
           } 
         }  if (mWidth != null) score += 4; 
         if (mHeight != null) score += 4; 
         if (mName != null) score += 3; 
         if (mModel != null) score += 3; 
         if (mTexture != null) score += 3;
 
         
         int runtimeBonus = 0;
         try {
           Object first = consts[0];
           if (mWidth != null) {
             float w = ((Float)invokeNoThrow(mWidth, first)).floatValue();
             if (w > 0.0F && w < 2048.0F) runtimeBonus += 2; 
           } 
           if (mHeight != null) {
             float h = ((Float)invokeNoThrow(mHeight, first)).floatValue();
             if (h > 0.0F && h < 2048.0F) runtimeBonus += 2; 
           } 
           if (mName != null) {
             String nm = (String)invokeNoThrow(mName, first);
             if (nm != null && !nm.isEmpty()) runtimeBonus++;
           
           } 
           if (mModel != null && invokeNoThrow(mModel, first) != null) runtimeBonus++; 
           if (mTexture != null && invokeNoThrow(mTexture, first) != null) runtimeBonus++; 
         } catch (Throwable throwable) {}
         score += runtimeBonus;
 
         
         if (score > bestScore) {
           bestScore = score;
           best = c;
         } 
       } catch (Throwable throwable) {}
     } 
     
     if (best == null) {
       log("[crsecond] enum bulunamadı (skorlayıcı).");
       
       return;
     } 
     
     CR_IconEnum = best;
     log("[crsecond] enum: " + CR_IconEnum.getName() + " (score=" + bestScore + ")");
 
     
     CR_getWidth = null; CR_getHeight = null; CR_getDisplayName = null; CR_getModel = null; CR_getTexture = null;
     for (Method m : CR_IconEnum.getDeclaredMethods()) {
       try {
         if (m.getParameterCount() == 0) {
           Class<?> rt = m.getReturnType();
           String rn = rt.getName();
           m.setAccessible(true);
           
           if (rt == float.class)
           { if (CR_getWidth == null) { CR_getWidth = m; }
             else if (CR_getHeight == null && m != CR_getWidth) { CR_getHeight = m; }  }
           else if (rt == String.class && CR_getDisplayName == null)
           { CR_getDisplayName = m; }
           else if (rn.contains("craftrise") && CR_getModel == null)
           { CR_getModel = m; }
           else if (rn.contains("crsecond") && CR_getTexture == null)
           { CR_getTexture = m; } 
         } 
       } catch (Throwable throwable) {}
     } 
     
     log("[crsecond] width: " + ((CR_getWidth != null) ? CR_getWidth.getName() : "yok"));
     log("[crsecond] height: " + ((CR_getHeight != null) ? CR_getHeight.getName() : "yok"));
     log("[crsecond] name: " + ((CR_getDisplayName != null) ? CR_getDisplayName.getName() : "yok"));
     log("[crsecond] model: " + ((CR_getModel != null) ? CR_getModel.getName() : "yok"));
     log("[crsecond] texture: " + ((CR_getTexture != null) ? CR_getTexture.getName() : "yok"));
 
     
     CR_constants.clear();
     try {
       Object[] consts = CR_IconEnum.getEnumConstants();
       if (consts != null) CR_constants.addAll(Arrays.asList(consts)); 
       log("[crsecond] constant count = " + ((consts != null) ? consts.length : 0));
     } catch (Throwable throwable) {}
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static void mapC08() {
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static Object newC08() {
     try {
       if (C08_CTOR == null) mapC08(); 
       if (C08_CTOR != null && ENUM_HAND_RIGHT != null) {
         Class<?>[] params = C08_CTOR.getParameterTypes();
         Object[] args = new Object[params.length];
 
         
         for (int i = 0; i < params.length; i++) {
           if (params[i].isEnum()) {
             args[i] = ENUM_HAND_RIGHT;
           } else if (params[i] == boolean.class) {
             args[i] = Boolean.valueOf(false);
           } else if (params[i] == int.class) {
             args[i] = Integer.valueOf(0);
           } else if (params[i] == float.class || params[i] == double.class) {
             args[i] = Float.valueOf(0.0F);
           } else {
             args[i] = null;
           } 
         } 
         
         return C08_CTOR.newInstance(args);
       } 
       log("[-] newC08 error: ctor or EnumHand.RIGHT null");
       return null;
     } catch (Throwable t) {
       log("[-] newC08 error: " + t.getMessage());
       return null;
     } 
   }
   
   public static Object newC08(Object hand) {
     try {
       if (C08_CTOR == null) mapC08(); 
       if (C08_CTOR != null) {
         Class<?>[] params = C08_CTOR.getParameterTypes();
         Object[] args = new Object[params.length];
         
         for (int i = 0; i < params.length; i++) {
           if (params[i].isEnum()) {
             args[i] = hand;
           } else if (params[i] == boolean.class) {
             args[i] = Boolean.valueOf(false);
           } else if (params[i] == int.class) {
             args[i] = Integer.valueOf(0);
           } else if (params[i] == float.class || params[i] == double.class) {
             args[i] = Float.valueOf(0.0F);
           } else {
             args[i] = null;
           } 
         } 
         
         return C08_CTOR.newInstance(args);
       } 
       log("[-] newC08(hand) error: ctor null");
       return null;
     } catch (Throwable t) {
       log("[-] newC08(hand) error: " + t.getMessage());
       return null;
     } 
   }
   
   public static void mapThirdPersonView() {
     if (thirdPersonView != null)
       return;  if (Minecraft == null) {
       log("[-] Error -> Minecraft class not mapped!");
       
       return;
     } 
     try {
       Object mcInstance = getMinecraftInstance();
       if (mcInstance == null) {
         log("[-] Error -> Minecraft instance is null!");
         
         return;
       } 
       Field bestCandidate = null;
       int originalValue = -1;
       
       for (Field f : Minecraft.getDeclaredFields()) {
         if (f.getType() == int.class) {
           f.setAccessible(true);
           
           try {
             boolean isStatic = Modifier.isStatic(f.getModifiers());
             int before = isStatic ? f.getInt((Object)null) : f.getInt(mcInstance);
 
             
             if (isStatic) {
               f.setInt((Object)null, 2);
             } else {
               f.setInt(mcInstance, 2);
             } 
             
             int after = isStatic ? f.getInt((Object)null) : f.getInt(mcInstance);
             
             if (after == 2) {
               bestCandidate = f;
               originalValue = before;
               
               break;
             } 
           } catch (Throwable throwable) {}
         } 
       } 
       if (bestCandidate != null) {
         thirdPersonView = bestCandidate;
         log("[+] thirdPersonView field found: " + bestCandidate
             .getName() + " in " + bestCandidate.getDeclaringClass().getName());
 
         
         if (originalValue != -1) {
           if (Modifier.isStatic(bestCandidate.getModifiers())) {
             bestCandidate.setInt((Object)null, originalValue);
           } else {
             bestCandidate.setInt(mcInstance, originalValue);
           } 
         }
       } else {
         
         log("[-] Error -> thirdPersonView field not found!");
       }
     
     } catch (Throwable t) {
       log("[-] Error in mapThirdPersonView: " + t);
     } 
   }
 
 
 
 
 
 
   
   public static void mapGameProfile() {
     if (EntityPlayer == null || m_getGameProfile != null)
       return;  try {
       for (Method m : EntityPlayer.getDeclaredMethods()) {
         if (m.getParameterCount() == 0 && !m.getReturnType().isPrimitive()) {
           String ret = m.getReturnType().getName().toLowerCase();
           if (ret.contains("gameprofile")) {
             m.setAccessible(true);
             m_getGameProfile = m;
             c_GameProfile = m.getReturnType();
             log("[+] getGameProfile -> " + m.getName());
             return;
           } 
         } 
       } 
       log("[-] getGameProfile not found!");
     } catch (Throwable t) {
       log("[-] mapGameProfile error: " + t.getMessage());
     } 
   }
   
   public static void mapPlayerPing() {
     if (m_getPlayerInfo != null && f_ping != null)
       return;  try {
       Object<?> netHandler = (Object<?>)NetHandlerPlayClient;
       if (netHandler == null) {
         log("[-] NetHandler null!");
         return;
       } 
       for (Method m : netHandler.getClass().getDeclaredMethods()) {
         if (m.getParameterCount() == 1 && !m.getParameterTypes()[0].isPrimitive()) {
           Class<?> rt = m.getReturnType();
           if (rt != null && rt != void.class) {
             m.setAccessible(true);
             m_getPlayerInfo = m;
             NetworkPlayerInfoClass = rt;
             log("[+] getPlayerInfo -> " + m.getName() + " return=" + rt.getName());
             break;
           } 
         } 
       } 
       if (NetworkPlayerInfoClass == null) {
         log("[-] NetworkPlayerInfoClass not found!");
         return;
       } 
       for (Field f : NetworkPlayerInfoClass.getDeclaredFields()) {
         if (f.getType() == int.class) {
           f.setAccessible(true);
           f_ping = f;
           log("[+] Ping field -> " + f.getName());
           break;
         } 
       } 
       if (f_ping == null) log("[-] Ping field not found!"); 
     } catch (Throwable t) {
       log("[-] mapPlayerPing error: " + t.getMessage());
     } 
   }
   
   public static Object getGameProfile(Object player) {
     try {
       if (m_getGameProfile == null) mapGameProfile(); 
       if (m_getGameProfile != null) return m_getGameProfile.invoke(player, new Object[0]); 
     } catch (Throwable t) {
       log("[-] getGameProfile error: " + t.getMessage());
     } 
     return null;
   }
   
   public static int getPlayerPing(Object player) {
     try {
       if (m_getPlayerInfo == null || f_ping == null) mapPlayerPing(); 
       if (m_getPlayerInfo == null || f_ping == null) return -1;
       
       Object<?> netHandler = (Object<?>)NetHandlerPlayClient;
       if (netHandler == null) return -1;
       
       Object profile = getGameProfile(player);
       if (profile == null) return -1;
       
       UUID uuid = (UUID)c_GameProfile.getMethod("getId", new Class[0]).invoke(profile, new Object[0]);
       Object info = m_getPlayerInfo.invoke(netHandler, new Object[] { uuid });
       if (info == null) return -1;
       
       return f_ping.getInt(info);
     } catch (Throwable t) {
       log("[-] getPlayerPing error: " + t.getMessage());
       return -1;
     } 
   }
   
   public static void mapDiscordRPC() {
     try {
       List<Class<?>> all = ClassUtils.getClasses();
       
       for (Class<?> c : all) {
         String name = c.getName().toLowerCase();
 
         
         if (name.contains("discordrpc")) {
           for (Method m : c.getDeclaredMethods()) {
             Class<?>[] p = m.getParameterTypes();
             String mn = m.getName().toLowerCase();
             
             if (mn.contains("initialize") && p.length >= 3 && p[0] == String.class) {
               DiscordRPC_CLASS = c;
               DiscordHandlers_CLASS = p[1];
               DiscordRPC_initialize = m;
             } 
             if (mn.contains("presence") && p.length == 1) {
               DiscordRPC_CLASS = c;
               DiscordPresence_CLASS = p[0];
               DiscordRPC_updatePresence = m;
             } 
             if (mn.contains("shutdown") && p.length == 0) DiscordRPC_shutdown = m; 
             if (mn.contains("callback") && p.length == 0) DiscordRPC_runCallbacks = m; 
             if (mn.contains("clear") && p.length == 0) DiscordRPC_clearPresence = m;
           
           } 
         }
         
         if (name.contains("discordrichpresence")) {
           DiscordPresence_CLASS = c;
           DiscordPresence_CTOR = c.getDeclaredConstructor(new Class[0]);
           DiscordPresence_CTOR.setAccessible(true);
         } 
 
         
         if (name.contains("discordeventhandlers")) {
           DiscordHandlers_CLASS = c;
           DiscordHandlers_CTOR = c.getDeclaredConstructor(new Class[0]);
           DiscordHandlers_CTOR.setAccessible(true);
         } 
 
         
         if (name.endsWith(".dll") || name.contains("discord.lib.dll")) {
           DLL_CLASS = c;
           for (Method m : c.getDeclaredMethods()) {
             String mn = m.getName().toLowerCase();
             Class<?>[] p = m.getParameterTypes();
             if (mn.contains("initialize") && p.length >= 3) DLL_initialize = m; 
             if (mn.contains("updatepresence") && p.length == 1) DLL_updatePresence = m; 
             if (mn.contains("shutdown") && p.length == 0) DLL_shutdown = m; 
             if (mn.contains("callback") && p.length == 0) DLL_runCallbacks = m; 
             if (mn.contains("clearpresence") && p.length == 0) DLL_clearPresence = m;
           
           } 
         } 
         
         if (name.contains("rpminigames")) {
           RPMiniGames_CLASS = c;
           for (Method m : c.getDeclaredMethods()) {
             String mn = m.getName().toLowerCase();
             if (mn.contains("generate") && m.getReturnType().getSimpleName().toLowerCase().contains("discordrichpresence")) {
               RPMiniGames_generate = m;
             }
             if (mn.contains("getdefault") && m.getReturnType().getSimpleName().toLowerCase().contains("discordrichpresence")) {
               RPMiniGames_getDefault = m;
             }
             if (mn.contains("getgamefromserver")) {
               RPMiniGames_getGameFromServer = m;
             }
           } 
         } 
       } 
 
       
       if (DiscordRPC_CLASS != null) System.out.println("[Mapper] DiscordRPC = " + DiscordRPC_CLASS.getName()); 
       if (DLL_CLASS != null) System.out.println("[Mapper] DLL = " + DLL_CLASS.getName()); 
       if (DiscordPresence_CLASS != null) System.out.println("[Mapper] Presence = " + DiscordPresence_CLASS.getName()); 
       if (DiscordHandlers_CLASS != null) System.out.println("[Mapper] Handlers = " + DiscordHandlers_CLASS.getName()); 
       if (RPMiniGames_CLASS != null) System.out.println("[Mapper] RPMiniGames = " + RPMiniGames_CLASS.getName());
     
     } catch (Throwable t) {
       t.printStackTrace();
     } 
   }
 
   
   public static void setPresenceField(Object presence, String field, Object value) {
     try {
       Field f = presence.getClass().getDeclaredField(field);
       f.setAccessible(true);
       f.set(presence, value);
     } catch (Throwable throwable) {}
   }
   
   public static void updatePresence(Object presence) {
     try {
       if (DiscordRPC_updatePresence != null) {
         DiscordRPC_updatePresence.invoke((Object)null, new Object[] { presence });
       } else if (DLL_updatePresence != null) {
         DLL_updatePresence.invoke((Object)null, new Object[] { presence });
       } 
     } catch (Throwable throwable) {}
   }
   
   public static void runCallbacks() {
     try {
       if (DiscordRPC_runCallbacks != null) { DiscordRPC_runCallbacks.invoke((Object)null, new Object[0]); }
       else if (DLL_runCallbacks != null) { DLL_runCallbacks.invoke((Object)null, new Object[0]); } 
     } catch (Throwable throwable) {}
   }
   
   public static void shutdownRPC() {
     try {
       if (DiscordRPC_shutdown != null) { DiscordRPC_shutdown.invoke((Object)null, new Object[0]); }
       else if (DLL_shutdown != null) { DLL_shutdown.invoke((Object)null, new Object[0]); } 
     } catch (Throwable throwable) {}
   }
   
   public static void mapC0BPacketEntityAction() {
     if (C0BPacketEntityAction != null && C0B_actionField != null && C0B_ctor != null && EnumPlayerAction_JUMP != null)
       return; 
     if (PacketClass == null || PacketBufferClass == null || EntityClass == null) {
       log("[-] Gereken sınıflar (PacketClass / PacketBuffer / Entity) maplenmemiş!");
       
       return;
     } 
     for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> clazz = iterator.next();
       if (clazz.isInterface() || Modifier.isAbstract(clazz.getModifiers()) || 
         !PacketClass.isAssignableFrom(clazz)) {
         continue;
       }
       Field enumField = null;
       for (Field f : clazz.getDeclaredFields()) {
         if (!Modifier.isStatic(f.getModifiers()) && 
           f.getType().isEnum()) {
           enumField = f;
           break;
         } 
       } 
       if (enumField == null) {
         continue;
       }
       
       boolean hasEntity = Arrays.<Field>stream(clazz.getDeclaredFields()).anyMatch(f -> EntityClass.isAssignableFrom(f.getType()));
       if (!hasEntity) {
         continue;
       }
 
       
       boolean hasRW = Arrays.<Method>stream(clazz.getDeclaredMethods()).filter(m -> (m.getParameterCount() == 1 && m.getParameterTypes()[0] == PacketBufferClass)).anyMatch(m -> (m.getReturnType() == void.class));
       if (!hasRW) {
         continue;
       }
       Constructor<?> validCtor = null;
       for (Constructor<?> ctor : clazz.getDeclaredConstructors()) {
         Class<?>[] params = ctor.getParameterTypes();
         if (params.length == 2 && EntityClass.isAssignableFrom(params[0]) && (params[1]
           .isEnum() || params[1] == int.class)) {
           validCtor = ctor;
           break;
         } 
       } 
       if (validCtor == null) {
         continue;
       }
       C0BPacketEntityAction = clazz;
       C0B_ctor = validCtor;
       C0B_actionField = enumField;
       
       log("[+] C0BPacketEntityAction = " + clazz.getName());
       log("[+] C0B_actionField = " + enumField.getName());
       log("[+] C0B_ctor = " + validCtor);
 
       
       try {
         Class<?> enumClass = enumField.getType();
         Object[] values = enumClass.getEnumConstants();
         if (values != null && values.length > 0) {
           for (Object value : values) {
             String s = value.toString().toLowerCase();
 
             
             if (values.length <= 5) {
               int ordinal = ((Enum)value).ordinal();
               if (ordinal == 1 || ordinal == 2) {
                 EnumPlayerAction_JUMP = (Enum)value;
                 log("[+] EnumPlayerAction_JUMP (by ordinal) = " + value.toString());
                 
                 break;
               } 
             } 
             
             if (EnumPlayerAction_JUMP == null || value.toString().length() < EnumPlayerAction_JUMP.toString().length()) {
               EnumPlayerAction_JUMP = (Enum)value;
             }
           } 
         }
       } catch (Throwable t) {
         log("[-] Enum çözümlemesi sırasında hata: " + t.getMessage());
       } 
       
       return; }
 
     
     log("[-] C0BPacketEntityAction bulunamadı!");
   }
   
   public static Object newC0BPacketEntityAction(Object entity, Enum<?> action) {
     if (C0BPacketEntityAction == null || C0B_ctor == null || C0B_actionField == null) {
       mapC0BPacketEntityAction();
       if (C0BPacketEntityAction == null || C0B_ctor == null || C0B_actionField == null) {
         throw new IllegalStateException("C0BPacketEntityAction mapping eksik");
       }
     } 
     try {
       Object packet = C0B_ctor.newInstance(new Object[] { entity, action });
       return packet;
     } catch (IllegalArgumentException e) {
       
       try {
         Object packet = C0B_ctor.newInstance(new Object[] { entity, Integer.valueOf(action.ordinal()) });
         return packet;
       } catch (Throwable ex) {
         throw new RuntimeException("C0BPacketEntityAction oluşturulamadı (ordinal fallback da başarısız)", ex);
       } 
     } catch (Throwable t) {
       throw new RuntimeException("C0BPacketEntityAction oluşturulamadı", t);
     } 
   }
   
   private static Object invokeNoThrow(Method m, Object target) {
     
     try { return m.invoke(target, new Object[0]); } catch (Throwable t) { return null; }
   
   }
   
   public static Object crGetByName(String constName) {
     
     try { if (CR_IconEnum == null) return null; 
       return Enum.valueOf(CR_IconEnum, constName); }
     catch (Throwable e) { log(e); return null; }
   
   } public static Float crWidth(Object e) { 
     try { return (CR_getWidth != null && e != null) ? (Float)CR_getWidth.invoke(e, new Object[0]) : null; }
     catch (Throwable t) { log(t); return null; }
      }
   public static Float crHeight(Object e) { 
     try { return (CR_getHeight != null && e != null) ? (Float)CR_getHeight.invoke(e, new Object[0]) : null; }
     catch (Throwable t) { log(t); return null; }
      }
   public static String crDisplayName(Object e) { 
     try { return (CR_getDisplayName != null && e != null) ? (String)CR_getDisplayName.invoke(e, new Object[0]) : null; }
     catch (Throwable t) { log(t); return null; }
      }
   public static Object crModel(Object e) { 
     try { return (CR_getModel != null && e != null) ? CR_getModel.invoke(e, new Object[0]) : null; }
     catch (Throwable t) { log(t); return null; }
      } public static Object crTexture(Object e) {
     
     try { return (CR_getTexture != null && e != null) ? CR_getTexture.invoke(e, new Object[0]) : null; }
     catch (Throwable t) { log(t); return null; }
   
   }
   
   public static void crDumpIcons() {
     if (CR_IconEnum == null) { log("[crsecond] önce mapCrsecondIconEnum()."); return; }
      
     try { Object[] arr = CR_IconEnum.getEnumConstants();
       if (arr == null) { log("[crsecond] enumConstants null"); return; }
        for (Object o : arr) {
         String nm = ((Enum)o).name();
         Float w = crWidth(o), h = crHeight(o);
         String dn = crDisplayName(o);
         log(" - " + nm + " | name=" + dn + " w=" + w + " h=" + h + " model=" + ((crModel(o) != null) ? 1 : 0) + " texture=" + ((crTexture(o) != null) ? 1 : 0));
       }  }
     catch (Throwable e) { log(e); }
   
   }
   public static void mapOnPlayerDamageBlock() {
     if (Minecraft_PlayerControllerMP_onPlayerDamageBlock != null)
       return; 
     if (PlayerControllerMP == null) {
       log("[-] PlayerControllerMP class not mapped!");
       
       return;
     } 
     try {
       for (Method m : PlayerControllerMP.getDeclaredMethods()) {
 
         
         if (m.getReturnType() == boolean.class) {
           
           Class<?>[] params = m.getParameterTypes();
           if (params.length == 2) {
             
             boolean hasBlockPos = (BlockPosClass != null && BlockPosClass.isAssignableFrom(params[0]));
             boolean hasEnumFacing = (EnumFacingClass != null && EnumFacingClass.isAssignableFrom(params[1]));
 
             
             if (hasBlockPos && hasEnumFacing) {
 
               
               String nameLower = m.getName().toLowerCase();
               if (nameLower.contains("damage") || nameLower.contains("block") || nameLower
                 .contains("dig") || nameLower.contains("attack")) {
                 Minecraft_PlayerControllerMP_onPlayerDamageBlock = m;
                 log("[+] onPlayerDamageBlock method found: " + m.getName() + " in " + PlayerControllerMP.getName()); return;
               } 
             } 
           } 
         } 
       }  log("[-] onPlayerDamageBlock not found!");
     } catch (Throwable t) {
       log("[-] Error in mapOnPlayerDamageBlock: " + t);
     } 
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static void mapCPacketPlayerDigging() {
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static Object newBlockPos(int x, int y, int z) {
     try {
       if (BlockPos == null) {
         log("[-] BlockPos sınıfı map edilmemiş!");
         return null;
       } 
       Constructor<?> ctor = BlockPos.getConstructor(new Class[] { int.class, int.class, int.class });
       ctor.setAccessible(true);
       return ctor.newInstance(new Object[] { Integer.valueOf(x), Integer.valueOf(y), Integer.valueOf(z) });
     } catch (Throwable t) {
       log("[-] newBlockPos hata: " + t.getMessage());
       
       return null;
     } 
   }
   
   public static void mapGetBlockMethod() {
     try {
       for (Method m : WorldClient.getDeclaredMethods()) {
         if (m.getParameterCount() == 1 && m
           .getParameterTypes()[0] == BlockPosClass && 
           !m.getReturnType().isPrimitive()) {
           getBlock = m;
           log("[+] getBlock: " + m.getName());
           break;
         } 
       } 
     } catch (Throwable t) {
       log("[-] Error mapGetBlockMethod: " + t);
     } 
   }
   
   public static void mapItemStack() {
     if (ItemStackbaba != null)
       return; 
     try {
       for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         int fieldIntCount = 0;
         Field candidateItem = null;
         Field candidateStackSize = null;
         Field candidateItemDamage = null;
         Method getItemMethod = null;
 
         
         for (Method m : clazz.getDeclaredMethods()) {
           if (m.getParameterCount() == 0 && m.getReturnType() != void.class) {
             m.setAccessible(true);
             getItemMethod = m;
             
             break;
           } 
         } 
         if (getItemMethod == null)
           continue; 
         Field[] fields = clazz.getDeclaredFields();
         for (Field field : fields) {
           field.setAccessible(true);
           Class<?> type = field.getType();
           
           if (type == int.class) {
             fieldIntCount++;
             if (candidateStackSize == null) {
               candidateStackSize = field;
             } else if (candidateItemDamage == null) {
               candidateItemDamage = field;
             } 
           } else if (!type.isPrimitive() && !type.getName().startsWith("java.") && candidateItem == null) {
             candidateItem = field;
           } 
         } 
         
         if (fieldIntCount >= 2 && candidateItem != null) {
           ItemStackbaba = clazz;
           ItemStackbaba_item = candidateItem;
           ItemStackbaba_stackSize = candidateStackSize;
           ItemStackbaba_itemDamage = candidateItemDamage;
           ItemStackbaba_getItem = getItemMethod;
           
           log("[+] ItemStack = " + clazz.getName());
           log("[+] item -> " + ItemStackbaba_item.getName());
           log("[+] stackSize -> " + ItemStackbaba_stackSize.getName());
           log("[+] itemDamage -> " + ItemStackbaba_itemDamage.getName());
           log("[+] getItem() -> " + ItemStackbaba_getItem.getName());
           
           return;
         } 
       } 
       log("[-] Failed to map ItemStack class.");
     } catch (Throwable t) {
       log("[-] mapItemStack error: " + t.getMessage());
     } 
   }
 
 
 
 
 
   
   public static void mapEntityItem() {
     if (EntityItemClass != null)
       return;  try {
       SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public * getEntityItem()") }, new FieldFilter[] { new FieldFilter("private int"), new FieldFilter("private int"), new FieldFilter("private int") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
 
       
       Class<?>[] matched = matcher.matchFrom(Main.classesR);
       EntityItemClass = (matched.length > 0) ? matched[0] : null;
       
       if (EntityItemClass == null) {
         log("[-] EntityItem not found!");
         return;
       } 
       log("[+] EntityItem = " + EntityItemClass.getName());
 
       
       for (Method m : EntityItemClass.getDeclaredMethods()) {
         if (m.getParameterCount() == 0 && m
           .getReturnType() != null && m
           .getReturnType().getSimpleName().toLowerCase().contains("itemstack")) {
           m.setAccessible(true);
           EntityItem_getItemStack = m;
           log("[+] getEntityItem() -> " + m.getName());
           break;
         } 
       } 
     } catch (Throwable t) {
       log("[-] mapEntityItem error: " + t.getMessage());
     } 
   }
 
   
   public static Object getItemStackFromEntityItem(Object ent) {
     if (EntityItem_getItemStack == null || ent == null) return null; 
     try {
       return EntityItem_getItemStack.invoke(ent, new Object[0]);
     } catch (Throwable t) {
       log("getItemStackFromEntityItem error: " + t.getMessage());
       return null;
     } 
   }
   
   public static void mapItem() {
     if (ItemClass != null)
       return;  try {
       for (Method m : ItemStackbaba.getDeclaredMethods()) {
         if (m.getName().equals(ItemStackbaba_getItem.getName())) {
           ItemClass = m.getReturnType();
           log("[+] Item class = " + ItemClass.getName());
           break;
         } 
       } 
     } catch (Throwable t) {
       log("[-] mapItem error: " + t.getMessage());
     } 
   }
   
   public static int getStackSize(Object itemStack) {
     try {
       return ItemStackbaba_stackSize.getInt(itemStack);
     } catch (Exception e) {
       log("getStackSize error: " + e.getMessage());
       return -1;
     } 
   }
   
   public static void setStackSize(Object itemStack, int size) {
     try {
       ItemStackbaba_stackSize.setInt(itemStack, size);
     } catch (Exception e) {
       log("setStackSize error: " + e.getMessage());
     } 
   }
   
   public static int getItemDamage(Object itemStack) {
     try {
       return ItemStackbaba_itemDamage.getInt(itemStack);
     } catch (Exception e) {
       log("getItemDamage error: " + e.getMessage());
       return -1;
     } 
   }
   
   public static Object getItem(Object itemStack) {
     try {
       return ItemStackbaba_getItem.invoke(itemStack, new Object[0]);
     } catch (Exception e) {
       log("getItem error: " + e.getMessage());
       return null;
     } 
   }
   
   public static String getItemName(Object itemStack) {
     try {
       Object item = ItemStackbaba_getItem.invoke(itemStack, new Object[0]);
       if (item == null) return "null"; 
       Method getName = item.getClass().getDeclaredMethod("getUnlocalizedName", new Class[0]);
       getName.setAccessible(true);
       return (String)getName.invoke(item, new Object[0]);
     } catch (Exception e) {
       log("getItemName error: " + e.getMessage());
       return "unknown";
     } 
   }
 
 
 
   
   private static boolean hasParameterlessCtor(Class<?> clazz) {
     for (Constructor<?> ctor : clazz.getDeclaredConstructors()) {
       if (ctor.getParameterCount() == 0) return true; 
     } 
     return false;
   }
   
   private static boolean hasParamlessStringMethod(Class<?> clazz) {
     for (Method m : clazz.getDeclaredMethods()) {
       if (m.getParameterCount() == 0 && m.getReturnType() == String.class) return true; 
     } 
     return false;
   }
   
   private static boolean implementsPacketInterface(Class<?> clazz) {
     for (Class<?> intf : clazz.getInterfaces()) {
       if (intf.getSimpleName().toLowerCase().contains("packet")) return true; 
     } 
     return false;
   }
 
   
   private static boolean hasBedSignature(Class<?> clazz) {
     return Arrays.<Field>stream(clazz.getDeclaredFields())
       .anyMatch(f -> (f.getType().isEnum() || f.getType() == boolean.class));
   }
 
   
   private static boolean hasAirSignature(Class<?> clazz) {
     return Arrays.<Field>stream(clazz.getDeclaredFields())
       .noneMatch(f -> (f.getType() == boolean.class));
   }
 
   
   private static boolean enumLooksLikeFacing(Object[] consts) {
     String joined = Arrays.toString(consts).toUpperCase();
     return (joined.contains("NORTH") || joined.contains("SOUTH") || joined.contains("UP") || joined.contains("DOWN"));
   }
 
   
   private static boolean enumLooksLikeDiggingAction(Object[] consts) {
     String joined = Arrays.toString(consts).toUpperCase();
     return (joined.contains("START") || joined.contains("STOP") || joined.contains("DROP"));
   }
   
   public static void mapRayTraceAndSideHit() {
     try {
       if (Minecraft == null) {
         log("[-] mapRayTraceAndSideHit: Minecraft sınıfı bulunamadı.");
         
         return;
       } 
       
       for (Method m : Minecraft.getDeclaredMethods()) {
         Class<?>[] params = m.getParameterTypes();
         if (params.length == 2 && params[0] == double.class && params[1] == float.class && RayTraceResult != null && m
 
 
           
           .getReturnType() == RayTraceResult) {
           rayTrace = m;
           rayTrace.setAccessible(true);
           log("[+] rayTrace metodu bulundu: " + m.getName());
           
           break;
         } 
       } 
       
       if (RayTraceResult != null) {
         for (Field f : RayTraceResult.getDeclaredFields()) {
           if (EnumFacing != null && f.getType() == EnumFacing) {
             sideHit = f;
             sideHit.setAccessible(true);
             log("[+] sideHit field'ı bulundu: " + f.getName());
             
             break;
           } 
         } 
       }
       if (rayTrace == null) log("[-] rayTrace metodu bulunamadı!"); 
       if (sideHit == null) log("[-] sideHit field'ı bulunamadı!");
     
     } catch (Throwable t) {
       log("[-] mapRayTraceAndSideHit hata: " + t.getMessage());
     } 
   }
 
 
 
 
   
   public static void mapPlayerSendMessage() {
     if (playerSendMessage != null)
       return; 
     try {
       for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         
         if (EntityPlayer != null && !clazz.isAssignableFrom(EntityPlayer))
           continue; 
         for (Method m : clazz.getDeclaredMethods()) {
           Class<?>[] p = m.getParameterTypes();
 
           
           if (p.length == 2 && p[0] == String.class && p[1] == int.class && m
             .getReturnType() == void.class) {
             m.setAccessible(true);
             playerSendMessage = m;
             log("[+] Mapped Player.sendMessage -> " + clazz.getName() + "." + m.getName());
             return;
           } 
         } 
       } 
       log("[-] Player.sendMessage bulunamadı!");
     } catch (Throwable t) {
       log("[-] mapPlayerSendMessage error: " + t.getMessage());
     } 
   }
 
   
   public static void playerSendMessage(Object player, String msg) {
     try {
       if (playerSendMessage == null) mapPlayerSendMessage(); 
       if (playerSendMessage != null) {
         playerSendMessage.invoke(player, new Object[] { msg, Integer.valueOf(31) });
       }
     } catch (Throwable t) {
       log("[-] playerSendMessage error: " + t.getMessage());
     } 
   }
   
   public static void mapEntityVillager() {
     if (EntityVillager != null)
       return;  if (entityAgeableClass == null) {
       log("[-] Error -> EntityAgeable not mapped yet!");
       
       return;
     } 
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         
         if (!entityAgeableClass.isAssignableFrom(c)) {
           continue;
         }
         boolean implementsMerchant = false;
         boolean implementsNpc = false;
         for (Class<?> iface : c.getInterfaces()) {
           String ifaceName = iface.getSimpleName().toLowerCase();
           if (ifaceName.contains("merchant")) implementsMerchant = true; 
           if (ifaceName.contains("npc")) implementsNpc = true; 
         } 
         if (!implementsMerchant || !implementsNpc) {
           continue;
         }
         Field[] fields = c.getDeclaredFields();
         boolean hasMerchantRecipeList = false;
         boolean hasVillageField = false;
         boolean hasProfessionInt = false;
         
         for (Field f : fields) {
           String typeName = f.getType().getSimpleName().toLowerCase();
           if (typeName.contains("merchantrecipelist")) hasMerchantRecipeList = true; 
           if (typeName.contains("village")) hasVillageField = true; 
           if (f.getType() == int.class) hasProfessionInt = true;
         
         } 
         
         boolean hasGetProfession = false;
         boolean hasSetProfession = false;
         boolean hasIsTrading = false;
         boolean hasGetCustomer = false;
         
         for (Method m : c.getDeclaredMethods()) {
           String name = m.getName().toLowerCase();
           if (m.getParameterCount() == 0 && m.getReturnType() == int.class && name.contains("profession"))
             hasGetProfession = true; 
           if (m.getParameterCount() == 1 && m.getParameterTypes()[0] == int.class && name.contains("profession"))
             hasSetProfession = true; 
           if (m.getParameterCount() == 0 && m.getReturnType() == boolean.class && name.contains("trading"))
             hasIsTrading = true; 
           if (m.getParameterCount() == 0 && m.getReturnType() != null && name.contains("customer")) {
             hasGetCustomer = true;
           }
         } 
         if (hasMerchantRecipeList && hasVillageField && hasProfessionInt && hasGetProfession && hasSetProfession && hasIsTrading && hasGetCustomer) {
           
           EntityVillager = c;
           log("[+] EntityVillager found: " + c.getName());
           
           return;
         } 
       } 
       log("[-] EntityVillager not found (pattern scan failed)");
     } catch (Throwable t) {
       log("[-] Error in mapEntityVillager: " + t);
     } 
   }
 
   
   public static void mapRayTraceResult() {
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         
         boolean hasEnumField = false;
         Field entityHitF = null;
         boolean hasVec3Field = false;
         
         for (Field f : c.getDeclaredFields()) {
           Class<?> ft = f.getType();
 
           
           if (ft.isEnum()) {
             hasEnumField = true;
           }
           
           if (Vec3 != null && ft == Vec3) {
             hasVec3Field = true;
           }
           
           if (EntityClass != null && ft == EntityClass) {
             entityHitF = f;
           }
         } 
 
         
         boolean hasEntityVec3Ctor = false;
         for (Constructor<?> ctor : c.getDeclaredConstructors()) {
           boolean hasEntityParam = false;
           boolean hasVec3Param = false;
           for (Class<?> pt : ctor.getParameterTypes()) {
             if (EntityClass != null && pt == EntityClass) hasEntityParam = true; 
             if (Vec3 != null && pt == Vec3) hasVec3Param = true; 
           } 
           if (hasEntityParam && hasVec3Param) {
             hasEntityVec3Ctor = true;
             
             break;
           } 
         } 
         
         if (hasEnumField && hasVec3Field && entityHitF != null && hasEntityVec3Ctor) {
           RayTraceResult = c;
           entityHitF.setAccessible(true);
           entityHitField = entityHitF;
           log("[+] RayTraceResult bulundu: " + c.getName());
           log("[+] entityHit alanı: " + entityHitField.getName());
           return;
         } 
       } 
       log("[-] RayTraceResult bulunamadı!");
     } catch (Throwable t) {
       log("[-] mapRayTraceResult hata: " + t.getMessage());
     } 
   }
 
 
 
 
 
 
 
   
   public static void mapCraftriseItemClass() {
     if (CraftriseItemClass != null)
       return; 
     try {
       for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         Field[] fields = clazz.getDeclaredFields();
         
         List<Field> arrayFields = new ArrayList<>();
         List<Field> intFields = new ArrayList<>();
         Field decimalFormatField = null;
         Field emptyItemStatic = null;
         
         for (Field field : fields) {
           field.setAccessible(true);
           Class<?> type = field.getType();
           
           if (type.isArray() && type.getComponentType() == clazz) {
             arrayFields.add(field);
           }
           
           if (type == int.class) {
             intFields.add(field);
           }
           
           if (type == DecimalFormat.class) {
             decimalFormatField = field;
           }
           
           if (Modifier.isStatic(field.getModifiers()) && type == clazz) {
             emptyItemStatic = field;
           }
         } 
         
         if (arrayFields.size() >= 2 && intFields.size() >= 3 && emptyItemStatic != null) {
           CraftriseItemClass = clazz;
           armorInventoryField = arrayFields.get(0);
           mainInventoryField = arrayFields.get(1);
           currentItemField = intFields.get(intFields.size() - 1);
           Mapper.emptyItemStatic = emptyItemStatic;
           numberFormatterField = decimalFormatField;
           
           log("[+] Mapped CraftriseItemClass -> " + clazz.getName());
           log("[+] armorInventory -> " + armorInventoryField.getName());
           log("[+] mainInventory -> " + mainInventoryField.getName());
           log("[+] currentItem -> " + currentItemField.getName());
           log("[+] EMPTY_ITEM -> " + emptyItemStatic.getName());
           if (decimalFormatField != null) {
             log("[+] DecimalFormat -> " + decimalFormatField.getName());
           }
           return;
         } 
       } 
       log("[-] mapCraftriseItemClass: pattern matching failed");
     } catch (Throwable t) {
       log("[-] mapCraftriseItemClass error: " + t.getMessage());
     } 
   }
   
   public static Object[] getMainInventory(Object player) {
     try {
       Object inv = mainInventoryField.get(player);
       return (inv instanceof Object[]) ? (Object[])inv : null;
     } catch (Exception e) {
       return null;
     } 
   }
   
   public static Object[] getArmorInventory(Object player) {
     try {
       Object inv = armorInventoryField.get(player);
       return (inv instanceof Object[]) ? (Object[])inv : null;
     } catch (Exception e) {
       return null;
     } 
   }
   
   public static int getCurrentItemIndex(Object player) {
     try {
       return currentItemField.getInt(player);
     } catch (Exception e) {
       return -1;
     } 
   }
 
 
   
   public static void NetworkHandler() {
     if (NetworkHandler != null || PacketClass == null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       Type superType = clazz.getGenericSuperclass();
       if (superType instanceof ParameterizedType) {
         ParameterizedType pt = (ParameterizedType)superType;
         if (pt.getRawType() == SimpleChannelInboundHandler.class && (pt
           .getActualTypeArguments()).length == 1 && pt
           .getActualTypeArguments()[0] == PacketClass) {
           boolean hasLogger = false, hasMarkerO = false, hasMarkerE = false;
           Field channelField = null;
           for (Field f : clazz.getDeclaredFields()) {
             int mods = f.getModifiers();
             if (Modifier.isPrivate(mods) && Modifier.isStatic(mods) && Modifier.isFinal(mods) && f
               .getType() == Logger.class) hasLogger = true; 
             if (Modifier.isPublic(mods) && Modifier.isStatic(mods) && Modifier.isFinal(mods) && f
               .getType() == Marker.class)
               if (!hasMarkerO) { hasMarkerO = true; }
               else { hasMarkerE = true; }
                
             if (f.getType() == Channel.class) channelField = f; 
           } 
           if (hasLogger && hasMarkerO && hasMarkerE) {
             NetworkHandler = clazz;
             channel = channelField;
             if (channel == null) log("[-] Error -> channel field not found!"); 
             return;
           } 
         } 
       } 
     } 
     log("[-] Error -> NetworkHandler not found!");
   }
 
   
   public static void mapReachDistance() {
     try {
       if (PlayerControllerMP == null) {
         if (Minecraft == null)
           return;  Object mc = (theMinecraft != null) ? theMinecraft.get((Object)null) : null;
         if (mc == null)
           return; 
         for (Field f : Minecraft.getDeclaredFields()) {
           if (!Modifier.isStatic(f.getModifiers())) {
             f.setAccessible(true);
             Object ctrl = f.get(mc);
             if (ctrl != null && f.getType().getSimpleName().toLowerCase().contains("controller")) {
               playerController = f;
               PlayerControllerMP = ctrl.getClass();
               log("[ReachMapper] PlayerControllerMP bulundu: " + PlayerControllerMP.getName());
               
               break;
             } 
           } 
         } 
       } 
       if (PlayerControllerMP != null) {
         Object ctrl = Entity.getPlayerController();
         if (ctrl == null) {
           return;
         }
         if (blockReachDistanceField == null) {
           for (Field f : PlayerControllerMP.getDeclaredFields()) {
             if (!Modifier.isStatic(f.getModifiers()) && (f
               .getType() == float.class || f.getType() == double.class)) {
               f.setAccessible(true);
               double val = (f.getType() == float.class) ? f.getFloat(ctrl) : f.getDouble(ctrl);
               if (val >= 2.0D && val <= 8.0D) {
                 blockReachDistanceField = f;
                 log("[ReachMapper] blockReachDistance bulundu: " + f.getName() + " = " + val);
                 
                 return;
               } 
             } 
           } 
         }
         
         if (getBlockReachMethod == null) {
           for (Method m : PlayerControllerMP.getDeclaredMethods()) {
             if (!Modifier.isStatic(m.getModifiers()) && (m
               .getReturnType() == float.class || m.getReturnType() == double.class) && m
               .getParameterCount() == 0) {
               m.setAccessible(true);
               double val = ((Number)m.invoke(ctrl, new Object[0])).doubleValue();
               if (val >= 2.0D && val <= 8.0D) {
                 getBlockReachMethod = m;
                 log("[ReachMapper] getBlockReachDistance bulundu: " + m.getName() + " = " + val);
                 break;
               } 
             } 
           } 
         }
       } 
     } catch (Throwable t) {
       log("[ReachMapper] mapReachDistance error: " + t);
     } 
   }
 
   
   public static float getReachDistanceValue() {
     try {
       Object ctrl = Entity.getPlayerController();
       if (ctrl == null) return 0.0F;
       
       if (blockReachDistanceField != null) {
         return (blockReachDistanceField.getType() == float.class) ? blockReachDistanceField
           .getFloat(ctrl) : 
           (float)blockReachDistanceField.getDouble(ctrl);
       }
       if (getBlockReachMethod != null) {
         
         if (reachHandle != null) {
           return reachHandle.invoke(ctrl).floatValue();
         }
         return ((Number)getBlockReachMethod.invoke(ctrl, new Object[0])).floatValue();
       } 
     } catch (Throwable throwable) {}
     return 0.0F;
   }
 
   
   public static boolean setReachDistanceValue(float value) {
     try {
       Object ctrl = Entity.getPlayerController();
       if (ctrl == null) return false;
 
       
       if (blockReachDistanceField != null) {
         if (blockReachDistanceField.getType() == float.class) {
           blockReachDistanceField.setFloat(ctrl, value);
         } else {
           blockReachDistanceField.setDouble(ctrl, value);
         } 
         return true;
       } 
 
       
       if (getBlockReachMethod != null) {
         MethodType mt = MethodType.methodType(getBlockReachMethod.getReturnType());
         MethodHandle constant = MethodHandles.constant(getBlockReachMethod.getReturnType(), Float.valueOf(value));
         reachHandle = constant.asType(MethodType.methodType(getBlockReachMethod.getReturnType(), PlayerControllerMP));
         log("[ReachMapper] Method hook aktif → " + getBlockReachMethod.getName() + " value=" + value);
         return true;
       } 
     } catch (Throwable t) {
       log("[ReachMapper] setReachDistanceValue error: " + t);
     } 
     return false;
   }
   
   public static boolean hasFieldReach() {
     return (blockReachDistanceField != null);
   }
   public static boolean hasMethodReach() {
     return (getBlockReachMethod != null);
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static void mapManuels() {
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
     
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static void mapBlock() {
     if (Block != null)
       return; 
     SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public java.lang.String"), new MethodFilter("public void"), new MethodFilter("public float"), new MethodFilter("public final int"), new MethodFilter("public boolean") }, new FieldFilter[] { new FieldFilter("public static final"), new FieldFilter("private final") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = matcher.matchFrom((Class[])ClassUtils.getClasses().toArray((Object[])new Class[0]));
     
     for (Class<?> clazz : matched) {
       
       if (clazz.getSimpleName().equals("sг") || clazz.getName().contains("/sг")) {
         Block = clazz;
         
         for (Method method : clazz.getDeclaredMethods()) {
           int mods = method.getModifiers();
           String retType = method.getReturnType().getSimpleName().toLowerCase();
           
           if (Modifier.isPublic(mods) && method.getParameterCount() == 0) {
             if (retType.contains("material")) {
               getMaterial = method;
             } else if (retType.equals("boolean") && method.getName().length() <= 3) {
               isSolid = method;
             } else if (retType.equals("string")) {
               getName = method;
             } else if (method.getReturnType().getSimpleName().equals(BlockState.getSimpleName())) {
               getDefaultState = method;
             } 
           }
         } 
         
         log("[+] Block class mapped to: " + clazz.getName());
         if (getMaterial != null) log("[+] getMaterial() found: " + getMaterial.getName()); 
         if (isSolid != null) log("[+] isSolid() found: " + isSolid.getName()); 
         if (getName != null) log("[+] getName() found: " + getName.getName()); 
         if (getDefaultState != null) log("[+] getDefaultState() found: " + getDefaultState.getName());
 
         
         return;
       } 
     } 
     log("[-] Block class mapping failed.");
   }
 
 
   
   private static double scoreReachValue(double v, boolean method) {
     double anchor = (v >= 4.75D) ? 5.0D : 4.5D;
     double base = -Math.abs(v - anchor) * 10.0D;
     if (v < 3.0D || v > 6.0D) base -= 15.0D; 
     if (method) base += 2.5D; 
     return base;
   }
   
   public static void TextureManager() {
     if (TextureManager != null)
       return;  SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public boolean") }, new FieldFilter[] { new FieldFilter("private static final org.apache.logging.log4j.Logger"), new FieldFilter("public final java.util.Map"), new FieldFilter("private final java.util.List"), new FieldFilter("private final java.util.Map") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = matcher.matchFrom(Main.classesR);
     TextureManager = (matched.length > 0) ? matched[0] : null;
     if (TextureManager != null) {
       getTextureManager = findMethod(Minecraft, 1, TextureManager, new Class[0]);
       renderEngine = findField(Minecraft, TextureManager, 1);
       if (renderEngine != null) renderEngine.setAccessible(true); 
       if (getTextureManager == null) log("[-] Error -> getTextureManager not found!"); 
       if (renderEngine == null) log("[-] Error -> renderEngine not found!"); 
     } else {
       log("[-] Error -> TextureManager not found!");
     } 
     
     for (Method mt : ReflectionUtils.getAllMethods(TextureManager)) {
       if (mt.getParameterCount() == 3 && mt.getParameterTypes()[0].equals(ResourceLocation) && mt.getParameterTypes()[1].equals(int.class) && mt.getParameterTypes()[2].equals(int.class)) {
         bindTexture = mt;
       }
     } 
   }
   
   public static void RenderManager() {
     if (RenderManager != null)
       return;  SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public boolean"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public void"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public void") }, new FieldFilter[] { new FieldFilter("public java.util.Map"), new FieldFilter("public java.util.Map"), new FieldFilter("private static final java.util.Map"), new FieldFilter("private static final java.lang.String[]"), new FieldFilter("private static final java.lang.String[]"), new FieldFilter("private boolean"), new FieldFilter("private boolean"), new FieldFilter("private boolean"), new FieldFilter("public double"), new FieldFilter("public double"), new FieldFilter("public double"), new FieldFilter("public double"), new FieldFilter("public double"), new FieldFilter("public double"), new FieldFilter("public float"), new FieldFilter("public float") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = matcher.matchFrom(Main.classesR);
     RenderManager = (matched.length > 0) ? matched[0] : null;
     if (RenderManager != null) {
       renderManager = findField(Minecraft, RenderManager, 2);
       renderManagerF = renderManager;
       if (renderManager == null) log("[-] Error -> renderManager not found!"); 
     } else {
       log("[-] Error -> RenderManager not found!");
     } 
   }
   
   public static void addToProcessPacket_Server() {
     if (INetHandlerPlayServer == null || PacketClass == null) {
       log("[-] Error -> INetHandlerPlayServer veya PacketClass bulunmamış!");
 
 
       
       return;
     } 
 
 
     
     try {
       addToProcessPacket_Server = Arrays.<Method>stream(ReflectionUtils.getAllMethods(INetHandlerPlayServer)).filter(m -> (m.getParameterCount() == 1)).filter(m -> (m.getParameterTypes()[0] == PacketClass || PacketClass.isAssignableFrom(m.getParameterTypes()[0]))).findFirst().orElse(null);
       
       if (addToProcessPacket_Server != null) {
         log("[+] Server-side processPacket method bulundu: " + addToProcessPacket_Server.getName());
       } else {
         log("[-] Error -> Server-side method bulunamadı!");
       } 
     } catch (Throwable t) {
       log("[-] Error -> addToProcessPacket_Server mapping hatası: " + t);
     } 
   }
 
   
   public static void findNetHandlerPlayServerInstance() {
     try {
       Object playerMP = Entity.getThePlayer();
       if (playerMP != null) {
         for (Field f : playerMP.getClass().getDeclaredFields()) {
           if (INetHandlerPlayServer != null && INetHandlerPlayServer.isAssignableFrom(f.getType())) {
             f.setAccessible(true);
             NetHandlerPlayServerInstance = f.get(playerMP);
             if (NetHandlerPlayServerInstance != null) {
               log("[+] NetHandlerPlayServerInstance bulundu (EntityPlayerMP): " + f.getName());
               
               return;
             } 
           } 
         } 
       }
       
       Object mcServer = getMinecraftInstance();
       if (mcServer != null) {
         for (Field f : mcServer.getClass().getDeclaredFields()) {
           if (INetHandlerPlayServer != null && INetHandlerPlayServer.isAssignableFrom(f.getType())) {
             f.setAccessible(true);
             NetHandlerPlayServerInstance = f.get(mcServer);
             if (NetHandlerPlayServerInstance != null) {
               log("[+] NetHandlerPlayServerInstance bulundu (MinecraftServer): " + f.getName());
               
               return;
             } 
           } 
         } 
       }
       
       log("[-] NetHandlerPlayServerInstance bulunamadı!");
     } catch (Throwable t) {
       log("[-] Error -> findNetHandlerPlayServerInstance: " + t);
     } 
   }
 
 
   
   public static void mapC00PacketKeepAlive() {
     if (C00PacketKeepAlive != null && C00_CTOR_INT != null && C00_idField != null) {
       return;
     }
     if (PacketBufferClass == null) {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         Method rI = null, wI = null;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getParameterCount() == 0 && m.getReturnType() == int.class && m.getName().toLowerCase().contains("read")) { rI = m; }
           else if (m.getParameterCount() == 1 && m.getParameterTypes()[0] == int.class && m
             .getReturnType() == void.class && m.getName().toLowerCase().contains("write")) { wI = m; }
         
         }  if (rI != null && wI != null) {
           PacketBufferClass = c;
           log("[*] PacketBufferClass -> " + c.getName());
           
           break;
         } 
       } 
     }
     if (PacketClass == null && PacketBufferClass != null) {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (c.isInterface() || !Modifier.isAbstract(c.getModifiers()))
           continue; 
         boolean hasRead = false, hasWrite = false;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getReturnType() == void.class && m.getParameterCount() == 1 && 
             m.getParameterTypes()[0] == PacketBufferClass)
           {
             if (!hasRead) { hasRead = true; }
             else if (!hasWrite) { hasWrite = true; break; }
              } 
         } 
         if (hasRead && hasWrite) {
           PacketClass = c;
           log("[*] PacketClass -> " + c.getName());
           
           break;
         } 
       } 
     }
     if (PacketClass == null || PacketBufferClass == null) {
       log("[-] mapC00PacketKeepAlive FAILED: PacketClass or PacketBufferClass null");
       
       return;
     } 
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (!PacketClass.isAssignableFrom(c) || 
           c.isInterface() || Modifier.isAbstract(c.getModifiers())) {
           continue;
         }
         Field idField = null;
         int intFieldCount = 0;
         for (Field f : c.getDeclaredFields()) {
           if (!Modifier.isStatic(f.getModifiers()) && 
             f.getType() == int.class) {
             idField = f;
             intFieldCount++;
           } 
         } 
         if (intFieldCount != 1 || idField == null) {
           continue;
         }
         boolean hasReadWrite = false;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getReturnType() == void.class && m.getParameterCount() == 1 && 
             m.getParameterTypes()[0] == PacketBufferClass) {
             hasReadWrite = true;
             break;
           } 
         } 
         if (!hasReadWrite) {
           continue;
         }
         boolean hasProcess = false;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getReturnType() == void.class && m
             .getParameterCount() == 1 && m
             .getParameterTypes()[0].getSimpleName().toLowerCase().contains("play")) {
             hasProcess = true;
             break;
           } 
         } 
         if (!hasProcess) {
           continue;
         }
         Constructor<?> ctorInt = null;
         for (Constructor<?> ctor : c.getDeclaredConstructors()) {
           if (ctor.getParameterCount() == 1 && ctor.getParameterTypes()[0] == int.class) {
             ctorInt = ctor;
             break;
           } 
         } 
         if (ctorInt == null) {
           continue;
         }
         C00PacketKeepAlive = c;
         C00_idField = idField;
         C00_CTOR_INT = ctorInt;
         
         C00_idField.setAccessible(true);
         C00_CTOR_INT.setAccessible(true);
         
         log("[+] C00PacketKeepAlive -> " + c.getName());
         log("    idField = " + C00_idField.getName());
         log("    ctor(int) = " + C00_CTOR_INT.getName());
         
         return;
       } 
       log("[-] C00PacketKeepAlive not found");
     } catch (Throwable t) {
       log("[-] mapC00PacketKeepAlive ERROR: " + t);
     } 
   }
   
   public static Object newKeepAlive(int id) {
     try {
       if (C00PacketKeepAlive == null || C00_CTOR_INT == null) mapC00PacketKeepAlive(); 
       return C00_CTOR_INT.newInstance(new Object[] { Integer.valueOf(id) });
     } catch (Throwable t) {
       log("[-] newKeepAlive error: " + t.getMessage());
       return null;
     } 
   }
   
   public static int getKeepAliveId(Object pkt) {
     try {
       if (C00_idField == null) mapC00PacketKeepAlive(); 
       return C00_idField.getInt(pkt);
     } catch (Throwable t) {
       log("[-] getKeepAliveId error: " + t.getMessage());
       return 0;
     } 
   }
   
   public static void setKeepAliveId(Object pkt, int id) {
     try {
       if (C00_idField == null) mapC00PacketKeepAlive(); 
       C00_idField.setInt(pkt, id);
     } catch (Throwable t) {
       log("[-] setKeepAliveId error: " + t.getMessage());
     } 
   }
 
 
 
 
 
   
   public static void mapSneakKey() {
     if (sneakKeybind != null)
       return; 
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (c.isInterface() || Modifier.isAbstract(c.getModifiers())) {
           continue;
         }
         Field[] fields = c.getDeclaredFields();
         int boolCount = 0;
         for (Field f : fields) {
           if (f.getType() == boolean.class) boolCount++;
         
         } 
         
         if (boolCount >= 1 && fields.length <= 6) {
           for (Field f : fields) {
             if (f.getType() == boolean.class) {
               f.setAccessible(true);
               f_KeyBinding_pressed = f;
               c_KeyBinding = c;
               
               break;
             } 
           } 
         }
       } 
       
       if (c_KeyBinding != null)
         for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
           for (Field f : c.getDeclaredFields()) {
             try {
               f.setAccessible(true);
               Object val = f.get((Object)null);
               if (val != null && c_KeyBinding.isAssignableFrom(val.getClass())) {
                 sneakKeybind = val;
                 break;
               } 
             } catch (Throwable throwable) {}
           } 
           if (sneakKeybind != null) {
             break;
           }
         }  
       if (sneakKeybind != null && f_KeyBinding_pressed != null) {
         log("[+] Mapped Sneak Key -> " + c_KeyBinding.getName() + "." + f_KeyBinding_pressed.getName());
       } else {
         log("[-] Sneak keybind not found!");
       }
     
     } catch (Throwable t) {
       log("[-] mapSneakKey error: " + t);
     } 
   }
   
   public static void setSneak(boolean value) {
     try {
       if (sneakKeybind == null || f_KeyBinding_pressed == null) {
         mapSneakKey();
       }
       if (sneakKeybind != null && f_KeyBinding_pressed != null) {
         f_KeyBinding_pressed.setBoolean(sneakKeybind, value);
       }
     } catch (Throwable t) {
       log("[-] setSneak error: " + t);
     } 
   }
   public static void Config() {
     if (partialTicks != null)
       return;  for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       for (Field field : clazz.getDeclaredFields()) {
         if (field.getName().equals("renderPartialTicks") && field.getType() == float.class) {
           partialTicks = field;
           Config = clazz;
           return;
         } 
       } 
     } 
     log("[-] Error -> partialTicks not found!");
   }
   
   public static void mapAttackDelayField() {
     if (Minecraft_attackDelayField != null) {
       return;
     }
     try {
       Field candidate = null;
       int instanceIntCount = 0;
       
       for (Field f : Minecraft.getDeclaredFields()) {
         if (!Modifier.isStatic(f.getModifiers()) && 
           f.getType() == int.class) {
           instanceIntCount++;
           candidate = f;
         } 
       } 
       if (instanceIntCount == 1 && candidate != null) {
         candidate.setAccessible(true);
         Minecraft_attackDelayField = candidate;
         log("Minecraft.attackDelay" + candidate.getName());
       } else {
         log("Minecraft.attackDelay field otomatik bulunamadı!");
       }
     
     } catch (Exception e) {
       e.printStackTrace();
     } 
   }
 
   
   private static boolean isConcrete(Class<?> c) {
     int m = c.getModifiers();
     return (!c.isInterface() && !c.isEnum() && !Modifier.isAbstract(m));
   }
   private static boolean hasWorldCtor(Class<?> c) {
     for (Constructor<?> ct : c.getDeclaredConstructors()) {
       if (ct.getParameterCount() == 1) {
         Class<?> p = ct.getParameterTypes()[0];
         String n = p.getSimpleName().toLowerCase();
         if (n.contains("world")) return true; 
       } 
     } 
     return false;
   }
   private static boolean simpleContains(Class<?> t, String key) {
     return (t != null && t.getSimpleName() != null && t.getSimpleName().toLowerCase().contains(key));
   }
   private static boolean looksLikeEntityPlayer(Class<?> t) {
     if (t == null) return false; 
     String n = t.getSimpleName().toLowerCase();
     return (n.contains("entityplayer") || n.equals("ɔǵ") || n.equals("ɔԓ") || n.contains("player"));
   }
   private static boolean looksLikeEntityAnimal(Class<?> t) {
     if (t == null) return false; 
     String n = t.getSimpleName().toLowerCase();
     return (n.contains("entityanimal") || n.contains("animal"));
   }
   private static boolean looksLikeEntity(Class<?> t) {
     if (t == null) return false; 
     String n = t.getSimpleName().toLowerCase();
     return (n.contains("entity") || n.equals("ɔʇ") || n.equals("ɔИ"));
   }
   private static boolean returnsStringNoArgs(Class<?> c) {
     for (Method m : c.getDeclaredMethods()) {
       if (m.getParameterCount() == 0 && m.getReturnType() == String.class) return true; 
     } 
     return false;
   }
   private static int countBoolFields(Class<?> c) {
     int k = 0;
     for (Field f : c.getDeclaredFields()) { if (f.getType() == boolean.class) k++;  }
      return k;
   }
   private static int countPrivateIntFields(Class<?> c) {
     int k = 0;
     for (Field f : c.getDeclaredFields()) {
       if (f.getType() == int.class && Modifier.isPrivate(f.getModifiers())) k++; 
     } 
     return k;
   }
   
   public static void mapInventoryContainerField() {
     if (inventoryContainerField != null)
       return; 
     try {
       Class<?> playerClass = EntityPlayer;
       if (playerClass == null) {
         log("[-] EntityPlayer class not mapped.");
         
         return;
       } 
       Object player = Entity.getThePlayer();
       if (player == null) {
         log("[-] Player instance is null.");
         
         return;
       } 
       for (Field field : playerClass.getDeclaredFields()) {
         Object containerInstance; field.setAccessible(true);
 
         
         try {
           containerInstance = field.get(player);
         } catch (Throwable t) {}
 
 
         
         if (containerInstance != null) {
           
           Class<?> containerClass = containerInstance.getClass();
           Field inventorySlotsField = null;
           
           for (Field containerField : containerClass.getDeclaredFields()) {
             containerField.setAccessible(true);
             
             try {
               Object slots = containerField.get(containerInstance);
               if (slots instanceof List && ((List)slots).size() >= 36) {
                 inventorySlotsField = containerField;
                 break;
               } 
             } catch (Throwable throwable) {}
           } 
           
           if (inventorySlotsField != null) {
             inventoryContainerField = field;
             Container = containerClass;
             inventorySlots = inventorySlotsField;
             
             log("[+] Mapped inventoryContainer -> " + field.getName());
             log("[+] Mapped Container class -> " + Container.getName());
             log("[+] Mapped inventorySlots -> " + inventorySlots.getName());
             return;
           } 
         } 
       } 
       log("[-] Failed to map inventoryContainer field.");
     } catch (Throwable t) {
       log("[-] mapInventoryContainerField error: " + t.getMessage());
     } 
   }
   
   public static void mapCPacketEntityAction_Action() {
     if (CPacketEntityAction_Action != null)
       return; 
     try {
       for (Class<?> cls : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (!cls.isEnum())
           continue; 
         boolean hasEnumCtor = false;
         for (Constructor<?> ctor : cls.getDeclaredConstructors()) {
           Class<?>[] p = ctor.getParameterTypes();
           if (p.length >= 2 && p[0] == String.class && p[1] == int.class) {
             hasEnumCtor = true;
             break;
           } 
         } 
         if (!hasEnumCtor) {
           continue;
         }
         boolean hasValues = false, hasValueOf = false;
         for (Method m : cls.getDeclaredMethods()) {
           if (m.getName().equals("values") && m.getReturnType().isArray()) {
             hasValues = true;
           }
           if (m.getName().equals("valueOf") && m.getParameterCount() == 1 && m
             .getParameterTypes()[0] == String.class) {
             hasValueOf = true;
           }
         } 
         if (!hasValues || !hasValueOf) {
           continue;
         }
         Field[] fields = cls.getDeclaredFields();
         List<Field> enumConstants = new ArrayList<>();
         for (Field f : fields) {
           if (Modifier.isStatic(f.getModifiers()) && Modifier.isFinal(f.getModifiers()) && f
             .getType() == cls) {
             enumConstants.add(f);
           }
         } 
         if (enumConstants.size() < 5) {
           continue;
         }
         Map<String, Field> constantsByName = new HashMap<>();
         for (Field f : enumConstants) {
           if (f.getName().startsWith("fake_"))
             continue;  constantsByName.put(f.getName().toUpperCase(Locale.ROOT), f);
         } 
 
         
         ACTION_OPEN_INVENTORY = constantsByName.get("OPEN_INVENTORY");
         ACTION_START_RIDING_JUMP = constantsByName.get("RIDING_JUMP");
         ACTION_STOP_SLEEPING = constantsByName.get("STOP_SLEEPING");
         ACTION_START_SPRINTING = constantsByName.get("START_SPRINTING");
         ACTION_STOP_SPRINTING = constantsByName.get("STOP_SPRINTING");
         ACTION_START_SNEAKING = constantsByName.get("START_SNEAKING");
         ACTION_STOP_SNEAKING = constantsByName.get("STOP_SNEAKING");
         
         CPacketEntityAction_Action = cls;
         System.out.println("[Mapper] CPacketEntityAction.Action mapped: " + cls.getName());
         return;
       } 
     } catch (Throwable t) {
       t.printStackTrace();
     } 
   }
   
   public static void mapEntityActionEnum() {
     if (EntityActionEnumClass != null)
       return;  try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (!c.isEnum())
           continue; 
         try {
           Field start = c.getDeclaredField("START_SNEAKING");
           Field stop = c.getDeclaredField("STOP_SNEAKING");
           if (start != null && stop != null) {
             EntityActionEnumClass = c;
             log("[+] EntityActionEnumClass bulundu: " + c.getName());
             break;
           } 
         } catch (NoSuchFieldException noSuchFieldException) {}
       } 
     } catch (Throwable t) {
       log("[-] mapEntityActionEnum error: " + t);
     } 
   }
   
   public static void mapEntityAgeable() {
     if (entityAgeableClass != null)
       return; 
     try {
       for (Class<?> c : Main.classesR)
       { if (!c.isInterface() && !Modifier.isAbstract(c.getModifiers()))
         
         { 
           if (EntityClass != null && EntityClass.isAssignableFrom(c.getSuperclass()))
           {
             for (Method m : c.getDeclaredMethods()) {
               if (m.getParameterCount() == 1 && 
                 !m.getReturnType().equals(void.class) && m
                 .getParameterTypes()[0].isAssignableFrom(c)) {
                 entityAgeableClass = c;
                 log("[+] EntityAgeable = " + c.getName());
                 break;
               } 
             } 
           }
           if (entityAgeableClass != null)
             break;  }  } 
     } catch (Throwable t) {
       log("[-] mapEntityAgeable error: " + t);
     } 
   }
   
   public static void mapEntityAnimal() {
     if (EntityAnimal != null) {
       return;
     }
     if (entityAgeableClass == null) {
       mapEntityAgeable();
       if (entityAgeableClass == null) {
         log("[-] EntityAgeable bulunamadı, EntityAnimal aranamadı.");
         
         return;
       } 
     } 
     try {
       Class<?> iAnimalsInterface = null;
 
       
       for (Class<?> c : Main.classesR) {
         if (c.isInterface()) {
           for (Method m : c.getDeclaredMethods()) {
             if (m.getReturnType() == boolean.class && m.getParameterCount() == 0) {
               iAnimalsInterface = c;
               log("[+] IAnimals = " + c.getName());
               break;
             } 
           } 
         }
         if (iAnimalsInterface != null) {
           break;
         }
       } 
       for (Class<?> c : Main.classesR) {
         if (!c.isInterface() && !Modifier.isAbstract(c.getModifiers())) {
           if (c.getSuperclass() == entityAgeableClass) {
             for (Class<?> iface : c.getInterfaces()) {
               if (iface == iAnimalsInterface) {
                 EntityAnimal = c;
                 log("[+] EntityAnimal = " + c.getName());
                 break;
               } 
             } 
           }
           if (EntityAnimal != null)
             break; 
         } 
       }  if (EntityAnimal == null) {
         log("[-] EntityAnimal bulunamadı.");
         
         return;
       } 
       
       for (Field f : EntityAnimal.getDeclaredFields()) {
         f.setAccessible(true);
         Class<?> type = f.getType();
         
         if (spawnableBlockField == null && Block != null && Block.isAssignableFrom(type)) {
           spawnableBlockField = f;
           log("[+] spawnableBlockField = " + f.getName());
         } else if (inLoveField == null && type == int.class) {
           inLoveField = f;
           log("[+] inLoveField = " + f.getName());
         } else if (playerInLoveField == null && EntityPlayer != null && EntityPlayer.isAssignableFrom(type)) {
           playerInLoveField = f;
           log("[+] playerInLoveField = " + f.getName());
         } 
       } 
 
       
       for (Method m : EntityAnimal.getDeclaredMethods()) {
         m.setAccessible(true);
         Class<?>[] p = m.getParameterTypes();
         Class<?> ret = m.getReturnType();
         
         if (isBreedingItemMethod == null && ret == boolean.class && p.length == 1 && p[0]
 
           
           .getSimpleName().toLowerCase().contains("itemstack")) {
           isBreedingItemMethod = m;
           log("[+] isBreedingItemMethod = " + m.getName());
         } else if (setInLoveMethod == null && ret == void.class && p.length == 1 && EntityPlayer != null && EntityPlayer
 
           
           .isAssignableFrom(p[0])) {
           setInLoveMethod = m;
           log("[+] setInLoveMethod = " + m.getName());
         } else if (isInLoveMethod == null && ret == boolean.class && p.length == 0) {
 
           
           isInLoveMethod = m;
           log("[+] isInLoveMethod = " + m.getName());
         } else if (canMateWithMethod == null && ret == boolean.class && p.length == 1 && p[0] == EntityAnimal) {
 
 
           
           canMateWithMethod = m;
           log("[+] canMateWithMethod = " + m.getName());
         } else if (resetInLoveMethod == null && ret == void.class && p.length == 0) {
 
           
           resetInLoveMethod = m;
           log("[+] resetInLoveMethod = " + m.getName());
         } 
       } 
     } catch (Throwable t) {
       log("[-] mapEntityAnimal error: " + t);
     } 
   }
 
   
   public static void mapEntityMob() {
     if (EntityMobClass != null) {
       return;
     }
     if (EntityCreatureClass == null) {
       log("[-] EntityCreatureClass bulunmamış, önce mapEntityCreature çalıştır");
       return;
     } 
     if (IMobClass == null)
     {
       for (Class<?> c : Main.classesR) {
         if (c.isInterface())
         {
           if ((c.getDeclaredMethods()).length == 0) {
             IMobClass = c;
             log("[+] IMobClass = " + c.getName());
             break;
           } 
         }
       } 
     }
     try {
       for (Class<?> c : Main.classesR) {
         if (!c.isInterface() && !Modifier.isAbstract(c.getModifiers()) && 
           EntityCreatureClass.isAssignableFrom(c)) {
 
           
           boolean implementsIMob = false;
           for (Class<?> iface : c.getInterfaces()) {
             if (iface == IMobClass) {
               implementsIMob = true;
               break;
             } 
           } 
           if (implementsIMob) {
             
             boolean hasExpField = false;
             boolean hasAttackEntityAsMob = false;
             boolean hasLightLevelCheck = false;
 
             
             for (Field f : c.getDeclaredFields()) {
               if (!Modifier.isStatic(f.getModifiers()) && f.getType() == int.class) {
                 hasExpField = true;
                 
                 break;
               } 
             } 
             for (Method m : c.getDeclaredMethods()) {
               Class<?>[] params = m.getParameterTypes();
 
               
               if (params.length == 1 && EntityClass != null && EntityClass.isAssignableFrom(params[0]) && m
                 .getReturnType() == boolean.class)
               {
                 if (methodUsesString(m, "ATTACK_DAMAGE")) {
                   hasAttackEntityAsMob = true;
                 }
               }
 
               
               if (params.length == 0 && m.getReturnType() == boolean.class && 
                 methodUsesString(m, "EnumSkyBlock") && 
                 methodUsesString(m, "getLightFromNeighbors")) {
                 hasLightLevelCheck = true;
               }
             } 
 
             
             if (hasExpField && hasAttackEntityAsMob && hasLightLevelCheck)
             { EntityMobClass = c;
               log("[+] EntityMobClass = " + c.getName()); break; } 
           } 
         } 
       } 
     } catch (Throwable t) {
       log("[-] mapEntityMob error: " + t);
     } 
   }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
   
   public static void mapSPacketCustomPayloadByContent() {
     try {
       if (PacketClass == null) {
         log("[-] PacketClass null, önce PacketClass'ı mapleyin!");
         
         return;
       } 
       Class<?> bestMatch = null;
       int bestScore = -1;
       
       for (Class<?> clazz : Main.classesR) {
         if (PacketClass.isAssignableFrom(clazz)) {
           
           Field stringField = null;
           Field bufferField = null;
           int score = 0;
 
           
           for (Field f : clazz.getDeclaredFields()) {
             f.setAccessible(true);
             if (f.getType() == String.class) {
               stringField = f;
               score++;
             } 
             String typeName = f.getType().getName();
             if (typeName.toLowerCase().contains("packetbuffer")) {
               bufferField = f;
               score++;
             } 
           } 
 
           
           boolean hasRead = false, hasWrite = false, hasProcess = false;
           
           for (Method m : clazz.getDeclaredMethods()) {
             Class<?>[] p = m.getParameterTypes();
             String retName = m.getReturnType().getName();
             
             if (p.length == 1 && p[0] != null) {
               String paramName = p[0].getName().toLowerCase();
 
               
               if (paramName.contains("packetbuffer") && retName.equals("void")) {
                 hasRead = true;
                 score++;
               } 
               
               if (paramName.contains("packetbuffer") && retName.equals("void")) {
                 hasWrite = true;
                 score++;
               } 
               
               if (paramName.contains("inethandlerplayclient") && retName.equals("void")) {
                 hasProcess = true;
                 score++;
               } 
             } 
           } 
           
           if (stringField != null && bufferField != null && hasRead && hasWrite && hasProcess && 
             score > bestScore) {
             bestScore = score;
             bestMatch = clazz;
           } 
         } 
       } 
       
       if (bestMatch != null) {
         SPacketCustomPayload = bestMatch;
         log("[+] SPacketCustomPayload mapped -> " + bestMatch.getName() + " (score: " + bestScore + ")");
       } else {
         log("[-] SPacketCustomPayload bulunamadı!");
       }
     
     } catch (Throwable t) {
       log("[-] Error mapping SPacketCustomPayload: " + t);
       t.printStackTrace();
     } 
   }
   
   public static void mapS08PacketPlayerPosLook() {
     if (S08PacketPlayerPosLook != null)
       return;  try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (PacketClass != null && !PacketClass.isAssignableFrom(c))
           continue; 
         Constructor<?> noarg = null, ctorBool = null, ctorSet = null;
         for (Constructor<?> ct : c.getDeclaredConstructors()) {
           Class<?>[] p = ct.getParameterTypes();
           if (p.length == 0) { noarg = ct; }
           else if (p.length == 6 && p[0] == double.class && p[1] == double.class && p[2] == double.class && p[3] == float.class && p[4] == float.class && p[5] == boolean.class)
           
           { ctorBool = ct; }
           else if (p.length == 6 && p[0] == double.class && p[1] == double.class && p[2] == double.class && p[3] == float.class && p[4] == float.class && Set.class
             
             .isAssignableFrom(p[5])) { ctorSet = ct; }
         
         }  if (noarg == null || (ctorBool == null && ctorSet == null))
           continue; 
         Method mx = null, my = null, mz = null, myaw = null, mpitch = null, monground = null;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getParameterCount() == 0) {
             Class<?> r = m.getReturnType();
             if (r == double.class) {
               if (mx == null) { mx = m; }
               else if (my == null) { my = m; }
               else if (mz == null) { mz = m; } 
             } else if (r == float.class) {
               if (myaw == null) { myaw = m; }
               else if (mpitch == null) { mpitch = m; } 
             } else if (r == boolean.class && monground == null) {
               monground = m;
             } 
           } 
         }  if (mx == null || my == null || mz == null || myaw == null || mpitch == null)
           continue; 
         if (ctorSet != null)
           for (Class<?> inner : c.getDeclaredClasses()) { if (inner.isEnum()) { S08FlagsEnum = inner; break; }
              }
            
         S08PacketPlayerPosLook = c;
         S08_CTOR_NOARG = noarg; S08_CTOR_NOARG.setAccessible(true);
         S08_CTOR_BOOL = ctorBool; if (S08_CTOR_BOOL != null) S08_CTOR_BOOL.setAccessible(true); 
         S08_CTOR_SET = ctorSet; if (S08_CTOR_SET != null) S08_CTOR_SET.setAccessible(true); 
         S08_getX = mx; S08_getX.setAccessible(true);
         S08_getY = my; S08_getY.setAccessible(true);
         S08_getZ = mz; S08_getZ.setAccessible(true);
         S08_getYaw = myaw; S08_getYaw.setAccessible(true);
         S08_getPitch = mpitch; S08_getPitch.setAccessible(true);
         S08_isOnGround = monground; if (S08_isOnGround != null) S08_isOnGround.setAccessible(true);
         
         log("[+] S08PacketPlayerPosLook -> " + c.getName());
         log("[+] ctors: noarg=" + S08_CTOR_NOARG.getName() + ((S08_CTOR_BOOL != null) ? (" bool=" + S08_CTOR_BOOL
             .getName()) : "") + ((S08_CTOR_SET != null) ? (" set=" + S08_CTOR_SET
             .getName()) : ""));
         if (S08FlagsEnum != null) log("[+] flags enum -> " + S08FlagsEnum.getName()); 
         return;
       } 
       log("[-] S08PacketPlayerPosLook not found!");
     } catch (Throwable t) {
       log("[-] mapS08PacketPlayerPosLook error: " + t.getMessage());
     } 
   }
   
   public static Object newS08(double x, double y, double z, float yaw, float pitch, boolean onGround) {
     try {
       if (S08PacketPlayerPosLook == null || (S08_CTOR_BOOL == null && S08_CTOR_SET == null)) mapS08PacketPlayerPosLook(); 
       if (S08_CTOR_BOOL != null) return S08_CTOR_BOOL.newInstance(new Object[] { Double.valueOf(x), Double.valueOf(y), Double.valueOf(z), Float.valueOf(yaw), Float.valueOf(pitch), Boolean.valueOf(onGround) }); 
       if (S08_CTOR_SET != null) {
         Set<?> flags = newS08EmptyFlags();
         return S08_CTOR_SET.newInstance(new Object[] { Double.valueOf(x), Double.valueOf(y), Double.valueOf(z), Float.valueOf(yaw), Float.valueOf(pitch), flags });
       } 
       return null;
     } catch (Throwable t) {
       log("[-] newS08 error: " + t.getMessage());
       return null;
     } 
   }
   
   private static Set<?> newS08EmptyFlags() {
     try {
       if (S08FlagsEnum != null) return EnumSet.noneOf(S08FlagsEnum.asSubclass(Enum.class)); 
     } catch (Throwable throwable) {}
     return Collections.emptySet();
   }
   
   public static void mapCPacketCustomPayloadByContent() {
     try {
       if (PacketClass == null) {
         log("[-] PacketClass null, önce PacketClass maplenmeli!");
         return;
       } 
       if (INetHandlerPlayServer == null) {
         log("[-] INetHandlerPlayServer null, önce maplenmeli!");
         
         return;
       } 
       Class<?> bestMatch = null;
       int bestScore = -1;
       
       for (Class<?> clazz : Main.classesR) {
         try {
           if (PacketClass.isAssignableFrom(clazz)) {
             
             int score = 0;
             Field stringField = null;
             Field byteBufField = null;
 
             
             for (Field f : clazz.getDeclaredFields()) {
               f.setAccessible(true);
               Class<?> ft = f.getType();
               
               if (ft == String.class) {
                 stringField = f;
                 score += 5;
               } 
               String typeName = ft.getName().toLowerCase();
               if (typeName.contains("bytebuf") || typeName.contains("packetbuffer")) {
                 byteBufField = f;
                 score += 5;
               } 
             } 
 
             
             boolean hasRead = false, hasWrite = false, hasProcess = false;
             for (Method m : clazz.getDeclaredMethods()) {
               m.setAccessible(true);
               Class<?>[] params = m.getParameterTypes();
               String ret = m.getReturnType().getName();
               
               if (params.length == 1) {
                 String pname = params[0].getName().toLowerCase();
 
                 
                 if ((pname.contains("bytebuf") || pname.contains("packetbuffer")) && ret.equals("void")) {
                   hasRead = true;
                   score += 10;
                 } 
                 
                 if ((pname.contains("bytebuf") || pname.contains("packetbuffer")) && ret.equals("void")) {
                   hasWrite = true;
                   score += 10;
                 } 
                 
                 if (INetHandlerPlayServer.isAssignableFrom(params[0]) && ret.equals("void")) {
                   hasProcess = true;
                   score += 10;
                 } 
               } 
             } 
 
             
             if (stringField != null && byteBufField != null && hasRead && hasWrite && hasProcess && 
               score > bestScore) {
               bestScore = score;
               bestMatch = clazz;
             } 
           } 
         } catch (Throwable throwable) {}
       } 
 
 
       
       if (bestMatch != null) {
         CPacketCustomPayload = bestMatch;
         log("[+] CPacketCustomPayload mapped -> " + bestMatch.getName() + " (score: " + bestScore + ")");
       } else {
         log("[-] CPacketCustomPayload bulunamadı!");
       }
     
     } catch (Throwable t) {
       log("[-] Error mapping CPacketCustomPayload: " + t);
       t.printStackTrace();
     } 
   }
 
 
 
 
 
   
   public static void mapBodyLeanFields() {
     if (EntityLivingBase == null || Entity.getThePlayer() == null) {
       log("[-] Error -> EntityLivingBase or player instance is null.");
       
       return;
     } 
     Object player = Entity.getThePlayer();
     Field[] fields = EntityLivingBase.getDeclaredFields();
     
     try {
       float ryaw = Entity.getRotationYawHead(player);
       float rrender = Entity.getRenderYawOffset(player);
       float prevRrender = Entity.getPrevRenderYawOffset(player);
       float prevRyaw = Entity.getPrevRotationYawHead(player);
       
       for (Field f : fields) {
         if (f.getType() == float.class) {
           
           f.setAccessible(true);
           float value = f.getFloat(player);
           
           if (rotationYawHead == null && Math.abs(value - ryaw) < 0.01F) {
             rotationYawHead = f;
             log("[+] rotationYawHead mapped: " + f.getName());
           } else if (renderYawOffset == null && Math.abs(value - rrender) < 0.01F) {
             renderYawOffset = f;
             log("[+] renderYawOffset mapped: " + f.getName());
           } else if (prevRenderYawOffset == null && Math.abs(value - prevRrender) < 0.01F) {
             prevRenderYawOffset = f;
             log("[+] prevRenderYawOffset mapped: " + f.getName());
           } else if (prevRotationYawHead == null && Math.abs(value - prevRyaw) < 0.01F) {
             prevRotationYawHead = f;
             log("[+] prevRotationYawHead mapped: " + f.getName());
           } 
         } 
       } 
       if (renderYawOffset == null || rotationYawHead == null || prevRenderYawOffset == null || prevRotationYawHead == null) {
         log("[-] Warning -> Some BodyLean fields could not be mapped. Check values or entity state.");
       }
     }
     catch (Throwable t) {
       log("[-] mapBodyLeanFields failed: " + t);
     } 
   }
   
   public static boolean hasLeanFields() {
     return (renderYawOffset != null && rotationYawHead != null && prevRenderYawOffset != null && prevRotationYawHead != null);
   }
 
 
 
 
   
   public static void setBodyLean(Object player, float lean) {
     try {
       if (rotationYawHead != null && renderYawOffset != null) {
         rotationYawHead.setAccessible(true);
         renderYawOffset.setAccessible(true);
         
         float baseYaw = renderYawOffset.getFloat(player);
         rotationYawHead.setFloat(player, baseYaw + lean);
       } 
     } catch (Throwable t) {
       log("[-] setBodyLean failed: " + t);
     } 
   }
 
 
 
 
 
   
   public static Field findField(Class<?> clazz, String fieldName) throws NoSuchFieldException {
     for (Field field : clazz.getDeclaredFields()) {
       if (field.getName().equals(fieldName)) {
         field.setAccessible(true);
         return field;
       } 
     } 
     throw new NoSuchFieldException("Field " + fieldName + " not found in class " + clazz.getName());
   }
 
   
   public static Method findMethod(Class<?> clazz, String methodName) throws NoSuchMethodException {
     for (Method method : clazz.getDeclaredMethods()) {
       if (method.getName().equals(methodName)) {
         method.setAccessible(true);
         return method;
       } 
     } 
     throw new NoSuchMethodException("Method " + methodName + " not found in class " + clazz.getName());
   }
 
 
   
   public static void EffectRenderer() {
     if (EffectRenderer != null) {
       return;
     }
 
 
 
 
     
     try {
       SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[0], new FieldFilter[] { new FieldFilter(String.format("protected %s", new Object[] { World.getName() })), new FieldFilter("private java.util.List"), new FieldFilter(String.format("private %s", new Object[] { TextureManager.getName() })), new FieldFilter("private java.util.Map") }-1, "craftrise");
 
 
 
 
       
       Class<?>[] matched = matcher.matchFrom(Main.classesR);
       EffectRenderer = (matched.length > 0) ? matched[0] : null;
       
       if (EffectRenderer == null) {
         log("[-] Error -> EffectRenderer not found!");
         return;
       } 
       log("[+] EffectRenderer = " + EffectRenderer.getName());
 
       
       for (Method m : EffectRenderer.getDeclaredMethods()) {
         Class<?>[] p = m.getParameterTypes();
         if (p.length >= 7 && p[0] == int.class && p[1] == double.class && p[2] == double.class && p[3] == double.class) {
 
 
 
           
           spawnEffectParticle = m;
           spawnEffectParticle.setAccessible(true);
           log("[+] spawnEffectParticle method = " + m.getName());
           
           break;
         } 
       } 
       if (spawnEffectParticle == null) {
         log("[-] Error -> spawnEffectParticle not found in EffectRenderer!");
       }
 
       
       if (theMinecraft != null) {
         for (Field f : theMinecraft.getType().getDeclaredFields()) {
           if (f.getType() == EffectRenderer) {
             f.setAccessible(true);
             effectRendererInstance = f;
             log("[+] effectRendererInstance field = " + f.getName());
             break;
           } 
         } 
         if (effectRendererInstance == null) {
           log("[-] Error -> effectRendererInstance field not found in Minecraft!");
         }
       } else {
         log("[-] Error -> theMinecraft not mapped yet!");
       }
     
     } catch (Throwable t) {
       log("[-] EffectRenderer mapping error: " + t.getClass().getSimpleName() + " : " + t.getMessage());
     } 
   }
 
   
   public static void getFlag() {
     if (getFlag != null || EntityClass == null)
       return;  getFlag = findMethod(EntityClass, 4, boolean.class, new Class[] { int.class });
     if (getFlag == null) {
       log("[-] Error -> getFlag not found!");
     }
   }
   
   public static void FloatContainer() {
     if (FloatContainer != null)
       return;  SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public float"), new MethodFilter("public float"), new MethodFilter("public float"), new MethodFilter("public float"), new MethodFilter("public float"), new MethodFilter("public float"), new MethodFilter("public float") }, new FieldFilter[] { new FieldFilter("private float"), new FieldFilter("private final Object") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = matcher.matchFrom(Main.classesR);
     FloatContainer = (matched.length > 0) ? matched[0] : null;
     if (FloatContainer == null) {
       log("[-] Error -> FloatContainer not found!");
     }
   }
 
 
 
 
 
   
   public static void Others() {
     try {
       getEntityHealth = Arrays.<Method>stream(ReflectionUtils.getAllMethods(EntityLivingBase)).filter(m -> m.toString().contains("public final float")).skip(1L).findFirst().orElse(null);
 
       
       fontRendererObj = Reflector.getFieldByType(Minecraft, FontRenderer);
 
       
       for (Constructor<?> ctor : NetHandlerPlayClient.getDeclaredConstructors()) {
         if (ctor.getParameterCount() == 4) {
           NetworkManager = ctor.getParameterTypes()[2];
           
           break;
         } 
       } 
       
       S12PacketEntityVelocity = Check_S12PacketVelocity();
 
 
 
 
 
 
       
       getStringWidth = Arrays.<Method>stream(ReflectionUtils.getAllMethods(FontRenderer)).filter(m -> (m.getReturnType() == int.class && m.getParameterCount() == 1 && m.getParameterTypes()[0] == String.class && Modifier.isPublic(m.getModifiers()))).findFirst().orElse(null);
 
 
 
 
 
 
 
 
 
       
       drawString = Arrays.<Method>stream(ReflectionUtils.getAllMethods(FontRenderer)).filter(m -> (m.getReturnType() == int.class && m.getParameterCount() >= 4 && m.getParameterTypes()[0] == String.class && (m.getParameterTypes()[1] == int.class || m.getParameterTypes()[1] == float.class) && m.getParameterTypes()[m.getParameterCount() - 2] == int.class && m.getParameterTypes()[m.getParameterCount() - 1] == boolean.class)).findFirst().orElse(null);
       
       if (drawString != null) {
         log("[+] drawString mapped -> " + drawString.getName());
       } else {
         log("[-] drawString NOT found!");
       } 
 
       
       for (Method method : GuiIngame.getDeclaredMethods()) {
         if (method.getParameterCount() == 2) {
           Class<?> p1 = method.getParameterTypes()[0];
           Class<?> p2 = method.getParameterTypes()[1];
           if (!p1.isPrimitive() && !p2.isPrimitive()) {
             ScaledResolution = p2;
             
             break;
           } 
         } 
       } 
       try {
         Constructor<?> constructor = ScaledResolution.getConstructor(new Class[] { Minecraft });
         Object scaledInstance = constructor.newInstance(new Object[] { Entity.getMinecraft() });
         detectMethods(ScaledResolution, scaledInstance);
       } catch (Exception e) {
         log("[ScaledResolution Error] " + e.getMessage());
         e.printStackTrace();
       } 
 
       
       Object player = Entity.getThePlayer();
       Method[] methods = EntityClass.getMethods();
       Method getEyeHeightMatched = null;
       int matchedCount = 0;
       
       for (Method method : methods) {
         if (Modifier.isPublic(method.getModifiers()) && method
           .getParameterCount() == 0 && method
           .getReturnType() == float.class) {
           try {
             float val = ((Float)method.invoke(player, new Object[0])).floatValue();
             if (val > 0.0F && val < 3.0F && val != 1.0F && val != 0.1F) {
               matchedCount++;
               getEyeHeightMatched = method;
             } 
           } catch (Exception e) {
             log("[getEyeHeight Error] " + e.getMessage());
           } 
         }
       } 
       
       if (matchedCount == 1) {
         getEyeHeight = getEyeHeightMatched;
       } else {
         log("[getEyeHeight] Match count invalid: " + matchedCount);
       }
     
     } catch (Exception e) {
       log("[Others() Fatal Error] " + e.getClass().getName() + ": " + e.getMessage());
       e.printStackTrace();
     } 
   }
 
   
   public static void GuiChest() {
     for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (clazz.getSuperclass() != null && 
         !clazz.getSuperclass().getName().equals("java.lang.Object")) {
         Constructor[] arrayOfConstructor = (Constructor[])clazz.getDeclaredConstructors();
         for (Constructor<?> ctor : arrayOfConstructor) {
           Class<?>[] params = ctor.getParameterTypes();
           if (arrayOfConstructor.length == 2 && 
             params.length == 2 && params[0] == params[1] && 
             
             !params[0].isPrimitive() && 
             !params[0].getName().startsWith("java.")) {
             GuiChest = clazz;
             
             break;
           } 
         } 
         if (GuiChest == clazz)
           break; 
       } 
     } 
     GuiContainer = GuiChest.getSuperclass();
     GuiContainer();
   }
   
   public static void mapCPacketPlayerAbilities() {
     try {
       for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> c = iterator.next();
         
         if ((PacketClass != null && !PacketClass.isAssignableFrom(c)) || 
           c.isInterface() || Modifier.isAbstract(c.getModifiers()))
           continue; 
         int boolCount = 0, floatCount = 0;
         Field fInvulnerable = null, fFlying = null, fAllowFlying = null, fCreativeMode = null;
         Field fFlySpeed = null, fWalkSpeed = null;
         
         for (Field f : c.getDeclaredFields()) {
           if (!Modifier.isStatic(f.getModifiers()))
           {
             if (f.getType() == boolean.class) {
               boolCount++;
               if (fInvulnerable == null) { fInvulnerable = f; }
               else if (fFlying == null) { fFlying = f; }
               else if (fAllowFlying == null) { fAllowFlying = f; }
               else if (fCreativeMode == null) { fCreativeMode = f; } 
             } else if (f.getType() == float.class) {
               floatCount++;
               if (fFlySpeed == null) { fFlySpeed = f; }
               else if (fWalkSpeed == null) { fWalkSpeed = f; }
             
             } 
           }
         } 
         if (boolCount == 4 && floatCount == 2) {
 
           
           boolean hasProcess = Arrays.<Method>stream(c.getDeclaredMethods()).anyMatch(m -> (m.getName().toLowerCase().contains("process") && m.getParameterCount() == 1 && m.getParameterTypes()[0].getSimpleName().toLowerCase().contains("playserver")));
 
 
           
           if (!hasProcess) {
             continue;
           }
           CPacketPlayerAbilities = c;
           CPacketPlayerAbilities_invulnerable = fInvulnerable;
           CPacketPlayerAbilities_flying = fFlying;
           CPacketPlayerAbilities_allowFlying = fAllowFlying;
           CPacketPlayerAbilities_creativeMode = fCreativeMode;
           CPacketPlayerAbilities_flySpeed = fFlySpeed;
           CPacketPlayerAbilities_walkSpeed = fWalkSpeed;
 
           
           fInvulnerable.setAccessible(true);
           fFlying.setAccessible(true);
           fAllowFlying.setAccessible(true);
           fCreativeMode.setAccessible(true);
           fFlySpeed.setAccessible(true);
           fWalkSpeed.setAccessible(true);
           
           log("[+] CPacketPlayerAbilities mapped: " + c.getName());
           return;
         }  }
       
       log("[-] CPacketPlayerAbilities bulunamadı!");
     } catch (Throwable t) {
       log("[-] mapCPacketPlayerAbilities hata: " + t.getMessage());
     } 
   }
   
   public static void mapCPacketConfirmTransaction() {
     if (CPacketConfirmTransaction != null)
       return; 
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if ((PacketClass != null && !PacketClass.isAssignableFrom(c)) || 
           c.isInterface() || Modifier.isAbstract(c.getModifiers()))
           continue; 
         Field fInt = null, fShort = null, fBool = null;
         
         for (Field f : c.getDeclaredFields()) {
           if (!Modifier.isStatic(f.getModifiers()))
             if (f.getType() == int.class || f.getType() == byte.class) { fInt = f; }
             else if (f.getType() == short.class) { fShort = f; }
             else if (f.getType() == boolean.class) { fBool = f; }
              
         } 
         if (fInt != null && fShort != null && fBool != null) {
           Constructor<?> ctor = null;
           for (Constructor<?> ct : c.getDeclaredConstructors()) {
             if (ct.getParameterCount() == 3 && (ct
               .getParameterTypes()[0] == int.class || ct.getParameterTypes()[0] == byte.class) && ct
               .getParameterTypes()[1] == short.class && ct
               .getParameterTypes()[2] == boolean.class) {
               ctor = ct;
               break;
             } 
           } 
           if (ctor != null) {
             CPacketConfirmTransaction = c;
             CPacketConfirmTransaction_CTOR = ctor;
             CPacketConfirmTransaction_windowId = fInt;
             CPacketConfirmTransaction_uid = fShort;
             CPacketConfirmTransaction_accepted = fBool;
             log("Mapped CPacketConfirmTransaction -> " + c.getName());
             return;
           } 
         } 
       } 
     } catch (Exception e) {
       log("Failed to map CPacketConfirmTransaction: " + e.getMessage());
     } 
   }
   
   public static void GuiContainer() {
     for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> clazz = iterator.next();
       if (Modifier.isAbstract(clazz.getModifiers()) && clazz.getSuperclass() == GuiScreen) {
 
 
         
         Field publicField = Arrays.<Field>stream(clazz.getDeclaredFields()).filter(f -> (Modifier.isPublic(f.getModifiers()) && !Modifier.isStatic(f.getModifiers()))).findFirst().orElse(null);
         Container = findContainerClassFromEntityPlayer(EntityPlayer);
 
 
 
         
         Field windowIdField = Arrays.<Field>stream(Container.getDeclaredFields()).filter(f -> (Modifier.isPublic(f.getModifiers()) && f.getType() == int.class)).findFirst().orElse(null);
         if (windowIdField != null) {
           windowId = windowIdField;
         } else {
           log("[-] Error -> windowId field not found in Container!");
         } 
         
         Field containerInventorySlots = null;
         for (Field field : Container.getDeclaredFields()) {
           if (Modifier.isPublic(field.getModifiers()) && List.class.isAssignableFrom(field.getType())) {
             Type genericType = field.getGenericType();
             if (genericType instanceof ParameterizedType) {
               ParameterizedType pt = (ParameterizedType)genericType;
               if ((pt.getActualTypeArguments()).length == 1) {
                 Type listType = pt.getActualTypeArguments()[0];
                 if (listType instanceof Class && !listType.equals(ItemStack)) {
                   containerInventorySlots = field;
                   Slot = (Class)listType;
                   Field slotsField = getListFieldOfType(Container, Slot);
                   Mapper.inventorySlots = slotsField;
                 } 
               } 
             } 
           } 
         } 
         
         Field inventorySlots = getFieldOfType(GuiContainer, Container);
         Container_inventorySlots = inventorySlots;
         
         if (Slot != null) {
 
 
 
 
           
           getStack = Arrays.<Method>stream(Slot.getDeclaredMethods()).filter(m -> (Modifier.isPublic(m.getModifiers()) && m.getReturnType() == ItemStack && m.getParameterCount() == 0)).findFirst().orElse(null);
           if (getStack == null) {
             log("[-] Error -> getStack method not found in Slot!");
           }
 
 
 
           
           Constructor<?> slotConstructor = Arrays.<Constructor>stream((Constructor[])Slot.getDeclaredConstructors()).filter(c -> (c.getParameterCount() >= 1)).findFirst().orElse(null);
           if (slotConstructor != null) {
             IInventory = slotConstructor.getParameterTypes()[0];
           } else {
             log("[-] Error -> Suitable constructor not found in Slot!");
           } 
         } 
         
         getSlot = findGetSlot();
       }  }
   
   }
   
   public static void mapSPacketRespawn() {
     if (SPacketRespawn != null)
       return; 
     try {
       Class<?> bestClass = null;
       Field fDim = null, fDiff = null, fGame = null, fWorld = null;
       Constructor<?> ctor = null;
       Method getDim = null, getDiff = null, getGame = null, getWorld = null;
       
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if ((PacketClass != null && !PacketClass.isAssignableFrom(c)) || 
           c.isInterface() || Modifier.isAbstract(c.getModifiers())) {
           continue;
         }
         boolean processMatch = false;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getParameterCount() == 1 && m
             .getParameterTypes()[0].getSimpleName().toLowerCase().contains("netHandlerPlayClient")) {
             processMatch = true;
             break;
           } 
         } 
         if (!processMatch) {
           continue;
         }
         Field dim = null, diff = null, game = null, world = null;
         int matchCount = 0;
         for (Field f : c.getDeclaredFields()) {
           if (!Modifier.isStatic(f.getModifiers())) {
             Class<?> t = f.getType();
             if (t == int.class) { dim = f; matchCount++; }
             else if (t.getSimpleName().equalsIgnoreCase("EnumDifficulty")) { diff = f; matchCount++; }
             else if (t.getSimpleName().equalsIgnoreCase("GameType")) { game = f; matchCount++; }
             else if (t.getSimpleName().equalsIgnoreCase("WorldType")) { world = f; matchCount++; } 
           } 
         }  if (matchCount < 4) {
           continue;
         }
         Constructor<?> foundCtor = null;
         for (Constructor<?> ct : c.getDeclaredConstructors()) {
           Class<?>[] p = ct.getParameterTypes();
           if (p.length == 4 && p[0] == int.class && p[1]
             
             .getSimpleName().equalsIgnoreCase("EnumDifficulty") && p[2]
             .getSimpleName().equalsIgnoreCase("WorldType") && p[3]
             .getSimpleName().equalsIgnoreCase("GameType")) {
             foundCtor = ct;
             
             break;
           } 
         } 
         
         Method mDim = null, mDiff = null, mGame = null, mWorld = null;
         for (Method m : c.getDeclaredMethods()) {
           if (m.getParameterCount() == 0) {
             Class<?> rt = m.getReturnType();
             if (rt == int.class) { mDim = m; }
             else if (rt.getSimpleName().equalsIgnoreCase("EnumDifficulty")) { mDiff = m; }
             else if (rt.getSimpleName().equalsIgnoreCase("GameType")) { mGame = m; }
             else if (rt.getSimpleName().equalsIgnoreCase("WorldType")) { mWorld = m; }
           
           } 
         } 
         if (dim != null && diff != null && game != null && world != null) {
           bestClass = c;
           fDim = dim; fDiff = diff; fGame = game; fWorld = world;
           ctor = foundCtor;
           getDim = mDim; getDiff = mDiff; getGame = mGame; getWorld = mWorld;
           
           break;
         } 
       } 
       if (bestClass != null) {
         SPacketRespawn = bestClass;
         SPacketRespawn_dimensionID = fDim;
         SPacketRespawn_difficulty = fDiff;
         SPacketRespawn_gameType = fGame;
         SPacketRespawn_worldType = fWorld;
         SPacketRespawn_CTOR = ctor;
         SPacketRespawn_getDimensionID = getDim;
         SPacketRespawn_getDifficulty = getDiff;
         SPacketRespawn_getGameType = getGame;
         SPacketRespawn_getWorldType = getWorld;
         log("SPacketRespawn" + bestClass);
       } else {
         log("SPacketRespawn bulunamadı!");
       } 
     } catch (Throwable t) {
       t.printStackTrace();
     } 
   }
 
   
   public static void mapC04PacketPlayerPosition() {
     try {
       for (Class<?> c : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if ((PacketClass != null && !PacketClass.isAssignableFrom(c)) || 
           c.isInterface() || Modifier.isAbstract(c.getModifiers()))
           continue; 
         int doubleCount = 0, boolCount = 0;
         Field fx = null, fy = null, fz = null, fg = null;
         for (Field f : c.getDeclaredFields()) {
           if (!Modifier.isStatic(f.getModifiers()))
             if (f.getType() == double.class) {
               doubleCount++;
               if (fx == null) { fx = f; }
               else if (fy == null) { fy = f; }
               else if (fz == null) { fz = f; } 
             } else if (f.getType() == boolean.class) {
               boolCount++;
               if (fg == null) fg = f; 
             }  
         } 
         if (doubleCount == 3 && boolCount >= 1) {
           for (Constructor<?> ct : c.getDeclaredConstructors()) {
             Class<?>[] p = ct.getParameterTypes();
             if (p.length == 4 && p[0] == double.class && p[1] == double.class && p[2] == double.class && p[3] == boolean.class) {
 
 
 
               
               C04PacketPlayerPosition = c;
               C04_CTOR_double_double_double_boolean = ct;
               C04_x = fx; C04_y = fy; C04_z = fz; C04_onGround = fg;
               fx.setAccessible(true); fy.setAccessible(true); fz.setAccessible(true); fg.setAccessible(true);
               ct.setAccessible(true);
               log("[+] C04PacketPlayerPosition mapped: " + c.getName());
               return;
             } 
           } 
         }
       } 
       log("[-] C04PacketPlayerPosition bulunamadı!");
     } catch (Throwable t) {
       log("[-] mapC04PacketPlayerPosition hata: " + t.getMessage());
     } 
   }
   
   public static Object newC04(double x, double y, double z, boolean onGround) {
     try {
       if (C04_CTOR_double_double_double_boolean != null) {
         return C04_CTOR_double_double_double_boolean.newInstance(new Object[] { Double.valueOf(x), Double.valueOf(y), Double.valueOf(z), Boolean.valueOf(onGround) });
       }
     } catch (Throwable t) {
       log("[Mapper] newC04 error: " + t);
     } 
     return null;
   }
   
   public static void mapC03C05C06() {
     if (C05PacketPlayerLook != null && C06PacketPlayerPosLook != null && C03PacketPlayer != null)
       return;  try {
       for (Class<?> base : (Iterable<Class<?>>)ClassUtils.getClasses()) {
         if (PacketClass != null && !PacketClass.isAssignableFrom(base))
           continue; 
         Class<?> foundC05 = null, foundC06 = null;
         Constructor<?> c05ctor = null, c06ctor = null;
         
         for (Class<?> inner : base.getDeclaredClasses()) {
           for (Constructor<?> ct : inner.getDeclaredConstructors()) {
             Class<?>[] p = ct.getParameterTypes();
             if (p.length == 3 && p[0] == float.class && p[1] == float.class && p[2] == boolean.class) {
               foundC05 = inner; c05ctor = ct;
             } else if (p.length == 6 && p[0] == double.class && p[1] == double.class && p[2] == double.class && p[3] == float.class && p[4] == float.class && p[5] == boolean.class) {
 
               
               foundC06 = inner; c06ctor = ct;
             } 
           } 
         } 
         
         if (foundC05 != null && foundC06 != null) {
           C03PacketPlayer = base;
           C05PacketPlayerLook = foundC05;
           C06PacketPlayerPosLook = foundC06;
           
           C05_CTOR = c05ctor; if (C05_CTOR != null) C05_CTOR.setAccessible(true); 
           C06_CTOR = c06ctor; if (C06_CTOR != null) C06_CTOR.setAccessible(true);
           
           log("[+] C03PacketPlayer -> " + base.getName());
           log("[+] C05PacketPlayerLook -> " + C05PacketPlayerLook.getName());
           log("[+] C06PacketPlayerPosLook -> " + C06PacketPlayerPosLook.getName());
           return;
         } 
       } 
       log("[-] C03/C05/C06 not found!");
     } catch (Throwable t) {
       log("[-] mapC03C05C06 error: " + t.getMessage());
     } 
   }
   
   public static Object newC03() {
     try {
       if (C03PacketPlayer == null) mapC03C05C06();
       
       Constructor<?> ctor = null;
       for (Constructor<?> ct : C03PacketPlayer.getDeclaredConstructors()) {
         if (ct.getParameterCount() == 0) {
           ctor = ct;
           ctor.setAccessible(true);
           
           break;
         } 
       } 
       if (ctor != null) {
         return ctor.newInstance(new Object[0]);
       }
       log("[-] newC03 error: default constructor not found!");
       return null;
     }
     catch (Throwable t) {
       log("[-] newC03 error: " + t.getMessage());
       return null;
     } 
   }
 
   
   public static Object newC05(float yaw, float pitch, boolean onGround) {
     try {
       if (C05_CTOR == null) mapC03C05C06(); 
       return (C05_CTOR != null) ? C05_CTOR.newInstance(new Object[] { Float.valueOf(yaw), Float.valueOf(pitch), Boolean.valueOf(onGround) }) : null;
     } catch (Throwable t) {
       log("[-] newC05 error: " + t.getMessage());
       return null;
     } 
   }
   
   public static Object newC06(double x, double y, double z, float yaw, float pitch, boolean onGround) {
     try {
       if (C06_CTOR == null) mapC03C05C06(); 
       return (C06_CTOR != null) ? C06_CTOR.newInstance(new Object[] { Double.valueOf(x), Double.valueOf(y), Double.valueOf(z), Float.valueOf(yaw), Float.valueOf(pitch), Boolean.valueOf(onGround) }) : null;
     } catch (Throwable t) {
       log("[-] newC06 error: " + t.getMessage());
       return null;
     } 
   }
   
   public static void mapInventoryPlayer() {
     if (InventoryPlayer != null)
       return; 
     for (Iterator<Class<?>> iterator = ClassUtils.getClasses().iterator(); iterator.hasNext(); ) { Class<?> clazz = iterator.next();
       
       try {
         boolean implIInv = false;
         for (Class<?> iface : clazz.getInterfaces()) {
           if (iface.getSimpleName().equals("IInventory")) {
             implIInv = true;
             break;
           } 
         } 
         if (!implIInv) {
           continue;
         }
 
 
         
         long arrCount = Arrays.<Field>stream(clazz.getDeclaredFields()).filter(f -> (f.getType().isArray() && f.getType().getComponentType().getSimpleName().contains("ItemStack"))).count();
         if (arrCount < 3L) {
           continue;
         }
         
         boolean hasEntityPlayerField = Arrays.<Field>stream(clazz.getDeclaredFields()).anyMatch(f -> f.getType().getSimpleName().contains("EntityPlayer"));
         if (!hasEntityPlayerField) {
           continue;
         }
         
         boolean hasSizeMethod = Arrays.<Method>stream(clazz.getDeclaredMethods()).anyMatch(m -> (m.getReturnType() == int.class && m.getParameterCount() == 0));
         if (!hasSizeMethod) {
           continue;
         }
         InventoryPlayer = clazz;
         log("[+] InventoryPlayer mapped: " + clazz.getName());
         return;
       } catch (Throwable throwable) {} }
 
     
     log("[-] Error -> InventoryPlayer not found!");
   }
 
   
   public static void getHeldItem() throws Exception {
     Class<?> itemStackClass = ItemStack;
     Class<?> playerClass = EntityPlayer;
     Object playerInstance = getPlayer();
     
     List<Method> itemStackMethods = new ArrayList<>();
     for (Method m : playerClass.getMethods()) {
       if (m.getReturnType() == itemStackClass && m.getParameterCount() == 0) {
         itemStackMethods.add(m);
       }
     } 
     
     List<Set<Method>> groups = new ArrayList<>();
 
     
     for (Method m : itemStackMethods) {
       Object resultM = m.invoke(playerInstance, new Object[0]);
       
       for (Set<Method> group : groups) {
         Method representative = group.iterator().next();
         Object resultR = representative.invoke(playerInstance, new Object[0]);
 
         
         boolean equal = (resultM == resultR || (resultM != null && resultM.equals(resultR)));
         
         if (equal) {
           group.add(m);
         }
       } 
 
       
       Set<Method> newGroup = new HashSet<>();
       newGroup.add(m);
       groups.add(newGroup);
     } 
     
     boolean getHeldItemSet = false;
     for (Set<Method> group : groups) {
       Method chosen = group.iterator().next();
       
       if (!getHeldItemSet) {
         getHeldItem = chosen;
         getHeldItemSet = true;
       } 
     } 
   }
   
   public static boolean methodUsesString(final Method method, final String search) {
     try {
       Class<?> declaringClass = method.getDeclaringClass();
       String resourcePath = "/" + declaringClass.getName().replace('.', '/') + ".class";
       try (InputStream in = declaringClass.getResourceAsStream(resourcePath)) {
         if (in == null) return false;
         
         ClassReader cr = new ClassReader(in);
         final boolean[] found = { false };
         
         cr.accept(new ClassVisitor(589824)
             {
               public MethodVisitor visitMethod(int access, String name, String desc, String signature, String[] exceptions) {
                 if (!name.equals(method.getName())) return super.visitMethod(access, name, desc, signature, exceptions); 
                 return new MethodVisitor(589824)
                   {
                     public void visitLdcInsn(Object cst) {
                       if (cst instanceof String && ((String)cst).contains(search)) {
                         found[0] = true;
                       }
                     }
                   };
               }
             }0);
         return found[0];
       } 
     } catch (Throwable t) {
       t.printStackTrace();
       
       return false;
     } 
   }
   public static void PlayerConnection() {
     if (EntityPlayerSP == null || NetHandlerPlayClient == null)
       return; 
     for (Field f : EntityPlayerSP.getDeclaredFields()) {
       if (f.getType().equals(NetHandlerPlayClient) && Modifier.isPrivate(f.getModifiers())) {
         f.setAccessible(true);
         playerConnection = f;
         System.out.println("[Mapper] playerConnection bulundu: " + f.getName());
         
         return;
       } 
     } 
     System.out.println("[Mapper] playerConnection alanı bulunamadı.");
   }
   
   public static void mapRenderArmFields() {
     try {
       if (EntityPlayerSP == null) { log("[-] mapRenderArmYawFields: EntityPlayerSP null"); return; }
        List<Field> cand = new ArrayList<>();
       for (Field f : EntityPlayerSP.getDeclaredFields()) {
         int n = f.getModifiers();
         if (!Modifier.isStatic(n) && f.getType() == float.class) { f.setAccessible(true); cand.add(f); }
       
       }  if (cand.size() < 2) { log("[-] mapRenderArmYawFields: float field < 2 (found=" + cand.size() + ")"); return; }
        Object player = getPlayer();
       if (player == null) { log("[-] mapRenderArmYawFields: player null"); return; }
       
       float yaw0 = safeGetRotYaw(player);
       float[] v0 = new float[cand.size()];
       for (int i = 0; i < cand.size(); ) { v0[i] = safeGetFloat((Field)cand.get(i), player); i++; }
        try { Thread.sleep(50L); } catch (InterruptedException interruptedException) {}
       float yaw1 = safeGetRotYaw(player);
       float[] v1 = new float[cand.size()];
       for (int j = 0; j < cand.size(); ) { v1[j] = safeGetFloat((Field)cand.get(j), player); j++; }
       
       int idxCurr = -1;
       double best = Double.MAX_VALUE;
       for (int k = 0; k < cand.size(); k++) {
         double s = Math.abs(wrapDeg((v1[k] - v0[k]) - wrapDeg((yaw1 - yaw0)))) + Math.abs(wrapDeg((v0[k] - yaw0)));
         if (s < best) { best = s; idxCurr = k; }
       
       }  if (idxCurr == -1) { log("[-] mapRenderArmYawFields: current yaw not matched"); return; }
        Field fCurr = cand.get(idxCurr);
       
       int idxPrev = -1;
       double bestPrev = Double.MAX_VALUE;
       for (int m = 0; m < cand.size(); m++) {
         if (m != idxCurr) {
           double s = Math.abs(wrapDeg((v1[m] - v0[idxCurr])));
           if (s < bestPrev) { bestPrev = s; idxPrev = m; }
         
         } 
       }  renderArmYaw = fCurr;
       prevRenderArmYaw = (idxPrev != -1) ? cand.get(idxPrev) : null;
       
       log("[+] renderArmYaw -> " + renderArmYaw.getName());
       if (prevRenderArmYaw != null) log("[+] prevRenderArmYaw -> " + prevRenderArmYaw.getName()); 
     } catch (Throwable t) {
       log("[-] mapRenderArmYawFields err: " + t.getMessage());
     } 
   }
   
   public static void mapForwardKey() {
     if (forwardKey != null || GameSettings == null || KeyBinding == null)
       return; 
     try {
       Object mc = theMinecraft.get((Object)null);
       Object gs = gameSettings.get(mc);
       if (gs == null)
         return; 
       for (Field f : GameSettings.getDeclaredFields()) {
         if (f.getType() == KeyBinding) {
           f.setAccessible(true);
           
           Object kb = f.get(gs);
           if (kb != null) {
 
 
 
             
             Field keyCodeField = Arrays.<Field>stream(KeyBinding.getDeclaredFields()).filter(x -> (x.getType() == int.class)).findFirst().orElse(null);
             if (keyCodeField != null)
             
             { keyCodeField.setAccessible(true);
               int code = keyCodeField.getInt(kb);
               
               if (code == 17 || code == 87 || code == 17)
               { forwardKey = f;
                 log("[+] forwardKey = " + forwardKey.getName() + " (keyCode = " + code + ")"); return; }  } 
           } 
         } 
       } 
     } catch (Throwable t) {
       log("[-] mapForwardKey() err: " + t.getMessage());
     } 
   }
 
 
   
   private static float safeGetFloat(Field f, Object o) {
     
     try { return f.getFloat(o); } catch (Throwable ignored) { return 0.0F; }
   
   } private static float safeGetRotYaw(Object player) {
     
     try { if (rotationYaw != null) return rotationYaw.getFloat(player);
       
       return Entity.getRotationYaw(player); }
     catch (Throwable ignored) { return 0.0F; }
   
   } private static float safeGetRotPitch(Object player) {
     
     try { if (rotationPitch != null) return rotationPitch.getFloat(player); 
       return Entity.getRotationPitch(player); }
     catch (Throwable ignored) { return 0.0F; }
   
   } private static double wrapDeg(double d) {
     double x = d % 360.0D;
     if (x >= 180.0D) x -= 360.0D; 
     if (x < -180.0D) x += 360.0D; 
     return x;
   }
   
   private static double avgAbsDiffDeg(float a0, float b0, float a1, float b1) {
     return (Math.abs(wrapDeg((a0 - b0))) + Math.abs(wrapDeg((a1 - b1)))) / 2.0D;
   }
   private static double avgAbsDiff(float a0, float b0, float a1, float b1) {
     return (Math.abs(a0 - b0) + Math.abs(a1 - b1)) / 2.0D;
   }
   
   public static void ItemBlock() {
     SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public static boolean"), new MethodFilter("public java.lang.String"), new MethodFilter("public java.lang.String"), new MethodFilter("public java.lang.String"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("private static"), new MethodFilter("private static"), new MethodFilter("private static"), new MethodFilter("private static"), new MethodFilter("private static"), new MethodFilter("public void") }, new FieldFilter[] { new FieldFilter("protected final"), new FieldFilter("private static final java.lang.String[]"), new FieldFilter("private static final java.lang.String[]"), new FieldFilter("private static final java.util.Map") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = matcher.matchFrom((Class[])ClassUtils.getClasses().toArray((Object[])new Class[0]));
     
     for (Class<?> clazz : matched) {
       if (clazz.getSuperclass() != null) {
         Field protectedFinalField = null;
         for (Field field : clazz.getDeclaredFields()) {
           int modifiers = field.getModifiers();
           if (Modifier.isProtected(modifiers) && Modifier.isFinal(modifiers)) {
             protectedFinalField = field;
             
             break;
           } 
         } 
         if (protectedFinalField != null) {
           ItemBlock = clazz;
           Item = clazz.getSuperclass();
           Block = protectedFinalField.getType();
           
           for (Method method : ItemBlock.getDeclaredMethods()) {
             if (Modifier.isPublic(method.getModifiers()) && method
               .getReturnType().equals(Block) && method
               .getParameterCount() == 0) {
               getBlock = method;
               
               break;
             } 
           } 
           if (getBlock == null)
           {
             log("[-] Error -> getBlock method not found in ItemBlock!");
           }
         } 
       } 
     } 
   }
 
 
 
 
 
 
 
 
 
 
 
   
   public static void InventoryPlayer() {
     SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public static int"), new MethodFilter("private int"), new MethodFilter("private int"), new MethodFilter("private int"), new MethodFilter("private int") }, new FieldFilter[] { new FieldFilter("public int"), new FieldFilter("public boolean"), new FieldFilter(String.format("public %s", new Object[] { EntityPlayer.getName() })), new FieldFilter(String.format("private %s", new Object[] { ItemStack.getName() })) }-1, "craftrise");
 
 
 
     
     Class<?>[] matched = matcher.matchFrom(Main.classesR);
     InventoryPlayer = (matched.length > 0) ? matched[0] : null;
   }
   
   public static void PlayerControllerMP() {
     if (PlayerControllerMP != null) {
       return;
     }
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
     
     SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public static void"), new MethodFilter("public static void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean"), new MethodFilter("public boolean") }, new FieldFilter[] { new FieldFilter("private final " + Minecraft.getName()), new FieldFilter("private static final java.util.Map"), new FieldFilter("private static final java.lang.String[]"), new FieldFilter("private static final java.lang.String[]"), new FieldFilter("public static final java.lang.String"), new FieldFilter("public static final java.lang.String"), new FieldFilter("public static final double"), new FieldFilter("public static final double"), new FieldFilter("private boolean"), new FieldFilter("public float"), new FieldFilter("public float") }, -1, "craftrise");
 
 
 
 
 
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = matcher.matchFrom(Main.classesR);
     PlayerControllerMP = (matched.length > 0) ? matched[0] : null;
     
     for (Method mt : ReflectionUtils.getAllMethods(PlayerControllerMP)) {
       if (mt.getParameterCount() == 5 && mt.getParameterTypes()[0].equals(int.class) && mt.getParameterTypes()[1].equals(int.class) && mt.getParameterTypes()[2].equals(int.class) && mt.getParameterTypes()[3].equals(int.class) && mt.getParameterTypes()[4].equals(EntityPlayer)) {
         windowClick = mt;
       }
     } 
     
     ItemStack = windowClick.getReturnType();
 
 
 
 
 
     
     onPlayerRightClick = Arrays.<Method>stream(PlayerControllerMP.getDeclaredMethods()).filter(m -> Modifier.isPublic(m.getModifiers())).filter(m -> (m.getReturnType() == boolean.class)).filter(m -> (m.getParameterCount() == 6)).findFirst().orElse(null);
     
     if (onPlayerRightClick != null) {
       Class<?>[] params = onPlayerRightClick.getParameterTypes();
       if (params.length >= 6) {
         BlockPos = params[3];
         EnumFacing = params[4];
         Vec3 = params[5];
         Field[] arrayOfField = EnumFacing.getDeclaredFields();
       } else {
         log("[-] Error -> onPlayerRightClick parameters do not match expected types!");
       } 
     } else {
       log("[-] Error -> onPlayerRightClick method not found!");
     } 
   }
   
   public static void IMob() {
     SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[0], new FieldFilter[] { new FieldFilter("public static final com.google.common.base.Predicate"), new FieldFilter("public static final com.google.common.base.Predicate") }, -1, "craftrise");
 
 
 
 
 
 
 
 
     
     Class<?>[] matched = matcher.matchFrom(Main.classesR);
     IMob = (matched.length > 0) ? matched[0] : null;
     
     if (IMob != null) {
       for (Field f : IMob.getDeclaredFields()) {
         if (Modifier.isStatic(f.getModifiers()) && Modifier.isFinal(f.getModifiers()) && f.getType().getName().contains("Predicate")) {
           if (IMob_mobSelector == null) {
             IMob_mobSelector = f;
           } else {
             IMob_VISIBLE_MOB_SELECTOR = f;
           } 
         }
       } 
       
       log("[+] IMob: " + IMob);
       log("[+] IMob.mobSelector: " + IMob_mobSelector);
       log("[+] IMob.VISIBLE_MOB_SELECTOR: " + IMob_VISIBLE_MOB_SELECTOR);
     } else {
       log("[-] Error -> IMob class not found!");
     } 
   }
   
   public static void printMappings() {
     for (Field field : Mapper.class.getDeclaredFields()) {
       try {
         field.setAccessible(true);
         Object value = field.get((Object)null);
         if (field.getType() == Method.class && value instanceof Method) {
           Method m = (Method)value;
           log("" + field.getName() + ": " + m.getDeclaringClass().getName() + "." + m.getName() + "()");
         } else if (field.getType() == Field.class && value instanceof Field) {
           Field f = (Field)value;
           log("" + field.getName() + ": " + f.getDeclaringClass().getName() + "." + f.getName());
         } else if (field.getType() == Class.class && value instanceof Class) {
           log("" + field.getName() + ": " + ((Class)value).getName());
         } 
       } catch (Exception e) {
         log("[-] Error -> Reflection error on field: " + field.getName());
       } 
     } 
   }
 
   
   private static Class<?> findWorldType(Class<?>[] classes) {
     try {
       for (Class<?> c : classes) {
         if (!c.isInterface() && !c.isEnum())
         
         { 
           boolean hasParse = false, hasNameGetter = false;
           for (Method m : c.getDeclaredMethods()) {
             if (Modifier.isStatic(m.getModifiers()) && m
               .getReturnType() == c && m
               .getParameterCount() == 1 && m
               .getParameterTypes()[0] == String.class) {
               hasParse = true;
             }
             if (!Modifier.isStatic(m.getModifiers()) && m
               .getReturnType() == String.class && m
               .getParameterCount() == 0) {
               hasNameGetter = true;
             }
           } 
           
           int selfStatics = 0;
           for (Field f : c.getDeclaredFields()) {
             int mod = f.getModifiers();
             if (Modifier.isStatic(mod) && 
               Modifier.isFinal(mod) && f
               .getType() == c) selfStatics++;
           
           } 
           if (hasParse && hasNameGetter && selfStatics >= 2) return c;  } 
       } 
     } catch (Throwable throwable) {}
     return null;
   }
   
   private static Class<?> findEnumDifficulty(Class<?>[] classes) {
     try {
       for (Class<?> c : classes) {
         if (c.isEnum())
         
         { Object[] consts = c.getEnumConstants();
           int n = (consts != null) ? consts.length : -1;
           
           boolean hasStaticFromInt = false, hasIdGetter = false;
           for (Method m : c.getDeclaredMethods()) {
             if (Modifier.isStatic(m.getModifiers()) && m
               .getReturnType() == c && m
               .getParameterCount() == 1 && (m
               .getParameterTypes()[0] == int.class || m.getParameterTypes()[0] == byte.class))
             {
               hasStaticFromInt = true;
             }
             if (!Modifier.isStatic(m.getModifiers()) && m
               .getReturnType() == int.class && m
               .getParameterCount() == 0)
             {
               hasIdGetter = true;
             }
           } 
 
           
           if (hasStaticFromInt && hasIdGetter && n >= 4 && n <= 6) return c;  } 
       } 
     } catch (Throwable throwable) {}
     return null;
   }
   
   private static Class<?> findGameTypeEnum(Class<?>[] classes) {
     try {
       for (Class<?> outer : classes) {
         Class<?>[] inners; 
         try { inners = outer.getDeclaredClasses(); } catch (Throwable t) {}
         for (Class<?> inner : inners) {
           if (inner.isEnum())
           
           { boolean hasGetById = false, hasId = false;
             for (Method m : inner.getDeclaredMethods()) {
               if (Modifier.isStatic(m.getModifiers()) && m
                 .getReturnType() == inner && m
                 .getParameterCount() == 1 && m
                 .getParameterTypes()[0] == int.class)
               {
                 hasGetById = true;
               }
               if (!Modifier.isStatic(m.getModifiers()) && m
                 .getReturnType() == int.class && m
                 .getParameterCount() == 0)
               {
                 hasId = true;
               }
             } 
             if (hasGetById && hasId) return inner;  } 
         } 
       } 
     } catch (Throwable throwable) {}
     return null;
   }
 
 
 
   
   public static void mapSPacketJoinGame() {
     try {
       if (GameTypeCls == null) GameTypeCls = findGameTypeEnum(Main.classesR); 
       if (EnumDifficultyCls == null) EnumDifficultyCls = findEnumDifficulty(Main.classesR); 
       if (WorldTypeCls == null) WorldTypeCls = findWorldType(Main.classesR);
 
       
       List<FieldFilter> ffs = new ArrayList<>();
       
       ffs.add(new FieldFilter("private int"));
       ffs.add(new FieldFilter("private boolean"));
       ffs.add(new FieldFilter("private int"));
       ffs.add(new FieldFilter("private int"));
       ffs.add(new FieldFilter("private boolean"));
       
       if (GameTypeCls != null) ffs.add(new FieldFilter("private " + GameTypeCls.getName())); 
       if (EnumDifficultyCls != null) ffs.add(new FieldFilter("private " + EnumDifficultyCls.getName())); 
       if (WorldTypeCls != null) ffs.add(new FieldFilter("private " + WorldTypeCls.getName()));
 
 
 
 
 
 
 
 
 
 
       
       SimpleClassMatcher matcher = new SimpleClassMatcher(new MethodFilter[] { new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public void"), new MethodFilter("public int"), new MethodFilter("public boolean"), new MethodFilter("public boolean") }, ffs.<FieldFilter>toArray(new FieldFilter[0]), -1, "craftrise");
 
 
 
       
       Class<?>[] candidates = matcher.matchFrom(Main.classesR);
 
       
       SPacketJoinGame = null;
       for (Class<?> c : candidates) {
         int iCnt = 0, bCnt = 0, refCnt = 0;
         boolean hasGT = (GameTypeCls == null), hasDiff = (EnumDifficultyCls == null), hasWT = (WorldTypeCls == null);
         
         for (Field f : c.getDeclaredFields()) {
           if (!Modifier.isStatic(f.getModifiers())) {
             Class<?> t = f.getType();
             if (t == int.class) { iCnt++; }
             else if (t == boolean.class) { bCnt++; }
             else
             { refCnt++;
               if (GameTypeCls != null && t == GameTypeCls) hasGT = true; 
               if (EnumDifficultyCls != null && t == EnumDifficultyCls) hasDiff = true; 
               if (WorldTypeCls != null && t == WorldTypeCls) hasWT = true;
                }
           
           } 
         } 
         if (iCnt >= 3 && bCnt >= 2 && refCnt >= 3 && hasGT && hasDiff && hasWT) {
           SPacketJoinGame = c;
           
           break;
         } 
       } 
       if (SPacketJoinGame != null) {
         log("[+] SPacketJoinGame: " + SPacketJoinGame.getName());
 
         
         for (Method m : SPacketJoinGame.getDeclaredMethods()) {
           if (m.getReturnType() == void.class && m.getParameterCount() == 1) {
             Class<?> p = m.getParameterTypes()[0];
             
             if (!Modifier.isInterface(p.getModifiers()))
               if (SPJG_readPacketData == null) { SPJG_readPacketData = m; }
               else if (SPJG_writePacketData == null && m != SPJG_readPacketData) { SPJG_writePacketData = m; }
                
           } else if (m.getReturnType() == void.class && m.getParameterCount() == 1 && 
             Modifier.isInterface(m.getParameterTypes()[0].getModifiers())) {
             
             SPJG_processPacket = m;
           } 
         } 
         
         if (SPJG_readPacketData != null) log("[+] readPacketData: " + SPJG_readPacketData); 
         if (SPJG_writePacketData != null) log("[+] writePacketData: " + SPJG_writePacketData); 
         if (SPJG_processPacket != null) log("[+] processPacket: " + SPJG_processPacket); 
       } else {
         log("[-] SPacketJoinGame not found (post-filter). Field/method deseni uyuşmadı.");
       } 
     } catch (Throwable t) {
       log("[-] Exception in mapSPacketJoinGame: " + t);
     } 
   }
   
   public static boolean Check_ChatComponentText(Class<?> clazz) {
     if (!ChatComponentStyle.isAssignableFrom(clazz)) return false; 
     for (Field field : clazz.getDeclaredFields()) {
       if (Modifier.isPrivate(field.getModifiers()) && Modifier.isFinal(field.getModifiers()) && field.getType() == String.class) {
         for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
           if ((constructor.getParameterTypes()).length == 1 && constructor.getParameterTypes()[0] == String.class) {
             return true;
           }
         } 
       }
     } 
     return false;
   }
   
   public static boolean Check_ChatComponentStyle(Class<?> clazz) {
     if (!Modifier.isAbstract(clazz.getModifiers()) || !IChatComponent.isAssignableFrom(clazz)) return false; 
     for (Field field : clazz.getDeclaredFields()) {
       if (Modifier.isProtected(field.getModifiers()) && List.class.isAssignableFrom(field.getType())) {
         Type genericType = field.getGenericType();
         if (genericType instanceof ParameterizedType) {
           ParameterizedType pt = (ParameterizedType)genericType;
           return ((pt.getActualTypeArguments()).length == 1 && pt.getActualTypeArguments()[0].equals(IChatComponent));
         } 
       } 
     } 
     return false;
   }
   
   public static boolean Check_IChatComponent(Class<?> clazz) {
     if (!clazz.isInterface()) return false; 
     for (Type iface : clazz.getGenericInterfaces()) {
       if (iface instanceof ParameterizedType) {
         ParameterizedType pt = (ParameterizedType)iface;
         if (pt.getRawType() == Iterable.class && (pt.getActualTypeArguments()).length == 1 && pt.getActualTypeArguments()[0] == clazz) {
           for (Method method : clazz.getMethods()) {
             if (method.getReturnType() == clazz && (method.getParameterTypes()).length == 1 && method.getParameterTypes()[0] == String.class) {
               return true;
             }
           } 
         }
       } 
     } 
     return false;
   }
   
   public static Class<?> Check_S12PacketVelocity() {
     for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       if (PacketClass.isAssignableFrom(clazz)) {
         for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
           Class<?>[] params = constructor.getParameterTypes();
           if (params.length == 4 && params[0] == int.class && params[1] == double.class && params[2] == double.class && params[3] == double.class) {
             return clazz;
           }
         } 
       }
     } 
     return null;
   }
   
   public static boolean Check_EntityPlayerSP(Class<?> cls) {
     boolean hasField = false, hasConstructor = false;
     for (Field f : cls.getDeclaredFields()) {
       if (Modifier.isProtected(f.getModifiers()) && f.getType().equals(Minecraft)) hasField = true; 
     } 
     for (Constructor<?> c : cls.getDeclaredConstructors()) {
       Class<?>[] p = c.getParameterTypes();
       if (p.length == 4 && p[0].equals(Minecraft)) {
         World = p[1];
         NetHandlerPlayClient = p[2];
         hasConstructor = true;
       } 
     } 
     return (hasField && hasConstructor);
   }
   
   public static void detectMethods(Class<?> scaledClass, Object scaledInstance) {
     for (Method method : scaledClass.getDeclaredMethods()) {
       if (Modifier.isPublic(method.getModifiers()) && method.getParameterCount() == 0 && method.getReturnType() == int.class) {
         try {
           method.setAccessible(true);
           int value = ((Integer)method.invoke(scaledInstance, new Object[0])).intValue();
           if (value >= 300 && value <= 2000) {
             widthMethod = method;
           } else if (value >= 1 && value <= 4) {
             scaleFactorMethod = method;
           }  if (value >= 300 && value <= 2000 && 
             !method.getName().contains(widthMethod.getName()))
           {
             heightMethod = method;
           }
         } catch (Exception e) {
           log("[-] Error -> detectMethods: " + e.getMessage());
         } 
       }
     } 
   }
 
   
   public static void SetMotionFields(Field field, double value) throws Exception {
     Object player = getPlayer();
     if (player == null) {
       log("[-] SetMotionFields: player is null");
       
       return;
     } 
     if (field == null) {
       log("[-] SetMotionFields: field is null");
       
       return;
     } 
     field.setAccessible(true);
     Object motionObj = field.get(player);
     
     if (motionObj == null) {
       log("[-] SetMotionFields: motionObj is null");
 
       
       return;
     } 
     
     try {
       Constructor<?> ctor = motionObj.getClass().getDeclaredConstructor(new Class[] { double.class });
       ctor.setAccessible(true);
       field.set(player, ctor.newInstance(new Object[] { Double.valueOf(value) }));
       return;
     } catch (NoSuchMethodException e) {
       
       try {
         for (Method m : motionObj.getClass().getDeclaredMethods()) {
           if (m.getParameterCount() == 1 && m.getParameterTypes()[0] == double.class) {
             m.setAccessible(true);
             m.invoke(motionObj, new Object[] { Double.valueOf(value) });
             return;
           } 
         } 
       } catch (Exception exception) {}
 
 
 
       
       try {
         for (Field f : motionObj.getClass().getDeclaredFields()) {
           if (f.getType() == double.class) {
             f.setAccessible(true);
             f.set(motionObj, Double.valueOf(value));
             return;
           } 
         } 
       } catch (Exception exception) {}
 
 
 
       
       try {
         Constructor[] arrayOfConstructor = (Constructor[])motionObj.getClass().getDeclaredConstructors();
         for (Constructor<?> c : arrayOfConstructor) {
           Class<?>[] params = c.getParameterTypes();
           if (params.length == 1 && (params[0] == double.class || params[0] == Double.class)) {
             c.setAccessible(true);
             field.set(player, c.newInstance(new Object[] { Double.valueOf(value) }));
             return;
           } 
         } 
       } catch (Exception ex) {
         log("[-] SetMotionFields: All methods failed, using fallback");
       } 
     } catch (Exception e) {
       log("[-] SetMotionFields error: " + e.getMessage());
       throw e;
     } 
   }
   
   public static Class<?> findContainerClassFromEntityPlayer(Class<?> entityPlayerClass) {
     Field[] fields = entityPlayerClass.getDeclaredFields();
     
     Map<Class<?>, List<Field>> typeToFields = new HashMap<>();
     
     for (Field field : fields) {
       Class<?> fieldType = field.getType();
       
       if (!fieldType.getName().contains("java.") && !fieldType.getName().contains("javax."))
       {
         
         if (!fieldType.isPrimitive()) {
           ((List<Field>)typeToFields.computeIfAbsent(fieldType, k -> new ArrayList())).add(field);
         }
       }
     } 
     for (Map.Entry<Class<?>, List<Field>> entry : typeToFields.entrySet()) {
       List<Field> fieldList = entry.getValue();
       if (fieldList.size() == 2) {
         return entry.getKey();
       }
     } 
     
     return null;
   }
   
   public static boolean containsMinecraftFields(Class<?> cls) {
     boolean hasLogger = false, hasProxy = false, hasDisplay = false;
     for (Field f : cls.getDeclaredFields()) {
       f.setAccessible(true);
       String name = f.getType().getName();
       int mod = f.getModifiers();
       if (name.equals("org.apache.logging.log4j.Logger") && Modifier.isStatic(mod) && Modifier.isFinal(mod))
         hasLogger = true; 
       if (name.equals("java.net.Proxy") && Modifier.isFinal(mod)) hasProxy = true; 
       if (name.equals("java.util.List") && f.getGenericType().getTypeName().contains("DisplayMode") && Modifier.isStatic(mod) && Modifier.isFinal(mod))
         hasDisplay = true; 
     } 
     return (hasLogger && hasProxy && hasDisplay);
   }
   
   public static Object getPlayer() {
     try {
       Object mc = theMinecraft.get((Object)null);
       return (mc != null) ? getThePlayer.invoke(mc, new Object[0]) : null;
     } catch (Exception e) {
       log("[-] Error -> getPlayer: " + e.getMessage());
       return null;
     } 
   }
 
   
   public static boolean Check_Block(Class<?> clazz) {
     for (Method m : clazz.getDeclaredMethods()) {
       if (Modifier.isStatic(m.getModifiers()) && m.getReturnType() == int.class) {
         Class<?>[] p = m.getParameterTypes();
         if (p.length == 1 && p[0] == clazz) {
           return true;
         }
       } 
     } 
     return false;
   }
 
   
   public static boolean Check_BlockPos(Class<?> clazz) {
     if (!Modifier.isFinal(clazz.getModifiers())) return false; 
     try {
       clazz.getDeclaredConstructor(new Class[] { int.class, int.class, int.class });
       return true;
     } catch (NoSuchMethodException e) {
       return false;
     } 
   }
   
   public static boolean Check_IBlockState(Class<?> clazz) {
     if (!clazz.isInterface()) return false; 
     for (Method m : clazz.getDeclaredMethods()) {
       if (m.getParameterCount() == 0 && m.getReturnType() != null && 
         m.getReturnType().getSimpleName().toLowerCase().contains("block")) {
         return true;
       }
     } 
     
     return false;
   }
 
   
   public static boolean Check_World(Class<?> clazz) {
     for (Method m : clazz.getDeclaredMethods()) {
       Class<?>[] p = m.getParameterTypes();
       if (p.length == 1 && BlockPos != null && p[0] == BlockPos && m.getReturnType() == IBlockState) {
         return true;
       }
     } 
     return false;
   }
 
   
   public static boolean Check_Tessellator(Class<?> clazz) {
     for (Method m : clazz.getDeclaredMethods()) {
       if (Modifier.isStatic(m.getModifiers()) && m.getParameterCount() == 0 && m.getReturnType() == clazz) {
         return true;
       }
     } 
     return false;
   }
 
   
   public static boolean Check_WorldRenderer(Class<?> clazz) {
     for (Method m : clazz.getDeclaredMethods()) {
       Class<?>[] p = m.getParameterTypes();
       if (p.length == 3 && p[0] == double.class && p[1] == double.class && p[2] == double.class && m
         .getReturnType() == clazz) {
         return true;
       }
     } 
     return false;
   }
 
 
 
 
   
   public static void Map_Block_Classes(List<Class<?>> classes) {
     for (Class<?> c : classes) {
       try {
         if (Block == null && Check_Block(c)) {
           Block = c;
           for (Method m : c.getDeclaredMethods()) {
             if (Modifier.isStatic(m.getModifiers()) && m.getReturnType() == int.class && m
               .getParameterCount() == 1 && m.getParameterTypes()[0] == c) {
               getIdFromBlock = m;
               break;
             } 
           } 
           log("[+] Block -> " + c.getName());
         } 
         if (BlockPos == null && Check_BlockPos(c)) {
           BlockPos = c;
           log("[+] BlockPos -> " + c.getName());
         } 
         if (IBlockState == null && Check_IBlockState(c)) {
           IBlockState = c;
           log("[+] IBlockState -> " + c.getName());
         } 
         if (World == null && Check_World(c)) {
           World = c;
           for (Method m : c.getDeclaredMethods()) {
             if (m.getParameterCount() == 1 && m.getParameterTypes()[0] == BlockPos && m.getReturnType() == IBlockState) {
               getBlockState = m;
               break;
             } 
           } 
           log("[+] World -> " + c.getName());
         } 
         if (Tessellator == null && Check_Tessellator(c)) {
           Tessellator = c;
           for (Method m : c.getDeclaredMethods()) {
             if (Modifier.isStatic(m.getModifiers()) && m.getParameterCount() == 0 && m.getReturnType() == c) {
               tessellatorInstance = m;
             }
             if (m.getReturnType() != null && WorldRenderer != null && m.getReturnType() == WorldRenderer) {
               tessellatorGetWorldRenderer = m;
             }
           } 
           log("[+] Tessellator -> " + c.getName());
         } 
         if (WorldRenderer == null && Check_WorldRenderer(c)) {
           WorldRenderer = c;
           for (Method m : c.getDeclaredMethods()) {
             if (m.getReturnType() == c && m.getParameterCount() == 3 && m.getParameterTypes()[0] == double.class) {
               worldRendererPos = m;
             }
             if (m.getReturnType() == c && m.getParameterCount() == 4 && m.getParameterTypes()[0] == float.class) {
               worldRendererColor = m;
             }
           } 
           log("[+] WorldRenderer -> " + c.getName());
         } 
       } catch (Throwable throwable) {}
     } 
   }
   
   public static void ClearLogs() {
     try {
       File log = new File("C:\\RenaProducts\\javalog.txt");
       if (!log.exists()) log.getParentFile().mkdirs(); 
       (new FileOutputStream(log, false)).close();
       File err = new File("C:\\RenaProducts\\errors.txt");
       if (!err.exists()) err.getParentFile().mkdirs(); 
       (new FileOutputStream(err, false)).close();
       logBuffer.setLength(0);
     } catch (IOException e) {
       System.err.println("Log clear error: " + e.getMessage());
     } 
   }
   
   public static Method findGetSlot() {
     try {
       Class<?> containerClass = Container;
       Class<?> slotClass = Slot;
       
       for (Method method : containerClass.getMethods()) {
         Class<?>[] params = method.getParameterTypes();
         if (params.length == 1 && params[0] == int.class)
         {
           if (method.getReturnType() == slotClass)
           {
             if (Modifier.isPublic(method.getModifiers()))
             {
               return method; }  }  } 
       } 
     } catch (Exception e) {
       e.printStackTrace();
     } 
     return null;
   }
   
   public static Method findMethodByReturn(Class<?> clazz, Class<?> returnType, Class<?>... params) {
     try {
       for (Method m : clazz.getDeclaredMethods()) {
         if (m.getReturnType() == returnType && 
           params.length == m.getParameterCount()) {
           boolean match = true;
           for (int i = 0; i < params.length; i++) {
             if (params[i] != null && m.getParameterTypes()[i] != params[i]) {
               match = false;
               break;
             } 
           } 
           if (match) {
             m.setAccessible(true);
             return m;
           }
         
         } 
       } 
     } catch (Exception e) {
       log("[findMethodByReturn] Hata: " + e.getMessage());
     } 
     return null;
   }
 
 
   
   public static void mapModelRenderer(List<Class<?>> loaded) {
     if (loaded == null || loaded.isEmpty()) {
       log("[-] mapModelRenderer: class listesi boş.");
       
       return;
     } 
     Class<?> hit = null;
 
 
 
     
     List<Class<?>> prefiltered = (List<Class<?>>)loaded.stream().filter(Mapper::preselectByRoughShape).collect(Collectors.toList());
 
     
     for (Class<?> c : prefiltered) {
       if (confirmModelRenderer(c)) { hit = c; break; }
     
     } 
     if (hit == null) {
       log("[-] ModelRenderer bulunamadı (şema kuralları sağlanmadı).");
       
       return;
     } 
     ModelRenderer = hit;
     log("[+] ModelRenderer = " + ModelRenderer.getName());
 
     
     mapFields_ModelRenderer(hit);
 
     
     mapMethods_ModelRenderer(hit);
 
     
     dumpSummary(hit);
   }
 
 
 
 
   
   private static boolean preselectByRoughShape(Class<?> c) {
     if (c.isInterface() || c.isEnum() || c.isAnnotation()) return false; 
     int mod = c.getModifiers();
     if (Modifier.isAbstract(mod)) return false;
     
     Field[] f = safeFields(c);
     Method[] m = safeMethods(c);
     Constructor[] arrayOfConstructor = (Constructor[])safeCtors(c);
 
     
     if (f.length < 23 || f.length > 31) return false;
 
     
     if (arrayOfConstructor.length < 2 || arrayOfConstructor.length > 4) return false;
 
     
     long pubCount = Arrays.<Method>stream(m).filter(mm -> Modifier.isPublic(mm.getModifiers())).count();
     if (pubCount < 12L) return false;
 
     
     long privCount = Arrays.<Method>stream(m).filter(mm -> Modifier.isPrivate(mm.getModifiers())).count();
     if (privCount < 1L || privCount > 3L) return false;
 
     
     int floats = 0, bools = 0, ints = 0, strings = 0, finals = 0, objects = 0;
     for (Field x : f) {
       Class<?> t = x.getType();
       if (t == float.class) { floats++; }
       else if (t == boolean.class) { bools++; }
       else if (t == int.class) { ints++; }
       else if (t == String.class) { strings++; }
       else { objects++; }
        if (Modifier.isFinal(x.getModifiers())) finals++;
     
     } 
     if (floats < 9) return false; 
     if (bools < 3) return false; 
     if (ints < 2) return false; 
     if (strings < 1) return false; 
     if (finals < 1) return false;
     
     return true;
   }
   
   private static boolean confirmModelRenderer(Class<?> c) {
     Field[] f = safeFields(c);
     Method[] m = safeMethods(c);
 
     
     List<Field> finalStrings = new ArrayList<>();
     for (Field x : f) {
       if (x.getType() == String.class && Modifier.isFinal(x.getModifiers())) {
         finalStrings.add(x);
       }
     } 
     if (finalStrings.size() != 1) return false;
 
     
     List<Method> voidF1 = findMethodsBySig(m, void.class, new Class[] { float.class });
     long publicVoidF1 = voidF1.stream().filter(mm -> Modifier.isPublic(mm.getModifiers())).count();
     if (publicVoidF1 < 2L) return false;
 
     
     List<Method> privateVoidF1 = (List<Method>)voidF1.stream().filter(mm -> Modifier.isPrivate(mm.getModifiers())).collect(Collectors.toList());
     if (privateVoidF1.size() < 1) return false;
 
     
     if (findFirstBySig(m, void.class, new Class[] { float.class, float.class, float.class }) == null) return false;
 
     
     if (findTextureSetterLike(c, m) == null) return false;
 
     
     if (findFirstBySig(m, void.class, new Class[] { c }) == null) return false;
 
     
     if (!hasAnyAddBoxLike(c, m)) return false;
     
     return true;
   }
 
 
 
 
   
   private static void mapFields_ModelRenderer(Class<?> mr) {
     Field[] f = safeFields(mr);
 
 
 
     
     mr_boxName = Arrays.<Field>stream(f).filter(x -> (x.getType() == String.class && Modifier.isFinal(x.getModifiers()))).findFirst().orElse(null);
 
 
     
     List<Field> bools = (List<Field>)Arrays.<Field>stream(f).filter(x -> (x.getType() == boolean.class)).collect(Collectors.toList());
     if (bools.size() >= 1) mr_showModel = bools.get(0); 
     if (bools.size() >= 2) mr_isHidden = bools.get(1); 
     if (bools.size() >= 3) mr_mirror = bools.get(2); 
     if (bools.size() >= 4) mr_mirrorV = bools.get(3);
 
 
     
     List<Field> ints = (List<Field>)Arrays.<Field>stream(f).filter(x -> (x.getType() == int.class)).collect(Collectors.toList());
     if (ints.size() >= 1) mr_textureWidth = ints.get(0); 
     if (ints.size() >= 2) mr_textureHeight = ints.get(1);
 
 
 
     
     mr_floatFields = (List<Field>)Arrays.<Field>stream(f).filter(x -> (x.getType() == float.class)).collect(Collectors.toList());
     
     logField("boxName", mr_boxName);
     logField("showModel", mr_showModel);
     logField("isHidden", mr_isHidden);
     logField("mirror", mr_mirror);
     logField("mirrorV", mr_mirrorV);
     logField("textureWidth", mr_textureWidth);
     logField("textureHeight", mr_textureHeight);
     log("    [+] float field sayısı = " + mr_floatFields.size());
   }
 
 
 
 
   
   private static void mapMethods_ModelRenderer(Class<?> mr) {
     Method[] m = safeMethods(mr);
 
 
 
     
     List<Method> publicVoidF1 = (List<Method>)findMethodsBySig(m, void.class, new Class[] { float.class }).stream().filter(mm -> Modifier.isPublic(mm.getModifiers())).collect(Collectors.toList());
 
 
     
     if (!publicVoidF1.isEmpty()) {
       
       if (publicVoidF1.size() >= 1) mr_render = publicVoidF1.get(0); 
       if (publicVoidF1.size() >= 2) mr_renderWithRotation = publicVoidF1.get(1); 
       if (publicVoidF1.size() >= 3) mr_postRender = publicVoidF1.get(2);
     
     } 
 
 
     
     mr_compileDisplayList = findMethodsBySig(m, void.class, new Class[] { float.class }).stream().filter(mm -> Modifier.isPrivate(mm.getModifiers())).findFirst().orElse(null);
 
     
     mr_setRotationPoint = findFirstBySig(m, void.class, new Class[] { float.class, float.class, float.class });
 
     
     Method texSetterA = findTextureSetterLike(mr, m);
     Method texSetterB = findTextureSetterLikeSecond(mr, m, texSetterA);
 
     
     mr_setTextureOffset = texSetterA;
     mr_setTextureSize = texSetterB;
 
     
     mr_addChild = findFirstBySig(m, void.class, new Class[] { mr });
 
     
     List<Method> addBoxLikes = findAddBoxLikes(mr, m);
     if (addBoxLikes.size() >= 1) mr_addBox_1 = addBoxLikes.get(0); 
     if (addBoxLikes.size() >= 2) mr_addBox_2 = addBoxLikes.get(1); 
     if (addBoxLikes.size() >= 3) mr_addBox_3 = addBoxLikes.get(2);
     
     logMethod("render", mr_render);
     logMethod("renderWithRotation", mr_renderWithRotation);
     logMethod("postRender", mr_postRender);
     logMethod("compileDisplayList(private)", mr_compileDisplayList);
     logMethod("setRotationPoint", mr_setRotationPoint);
     logMethod("setTextureOffset", mr_setTextureOffset);
     logMethod("setTextureSize", mr_setTextureSize);
     logMethod("addChild", mr_addChild);
     logMethod("addBox_1", mr_addBox_1);
     logMethod("addBox_2", mr_addBox_2);
     logMethod("addBox_3", mr_addBox_3);
   }
 
 
 
 
   
   private static boolean hasAnyAddBoxLike(Class<?> self, Method[] m) {
     return !findAddBoxLikes(self, m).isEmpty();
   }
   
   private static List<Method> findAddBoxLikes(Class<?> self, Method[] m) {
     List<Method> out = new ArrayList<>();
     for (Method mm : m) {
       if (Modifier.isPublic(mm.getModifiers())) {
         Class<?> rt = mm.getReturnType();
         Class<?>[] p = mm.getParameterTypes();
 
 
         
         if (match(p, new Class[] { float.class, float.class, float.class, int.class, int.class, int.class })) {
           out.add(mm);
         
         }
         else if (match(p, new Class[] { String.class, float.class, float.class, float.class, int.class, int.class, int.class })) {
           out.add(mm);
         
         }
         else if (p.length >= 6 && p[0] == float.class && p[1] == float.class && p[2] == float.class && p[3] == int.class && p[4] == int.class && p[5] == int.class) {
 
           
           out.add(mm);
         
         }
         else if (p.length >= 7 && countType(p, float.class) >= 3 && countType(p, int.class) >= 3) {
           
           out.add(mm);
         } 
       } 
     } 
     out.sort(Comparator.comparing(Mapper::sigKey));
     return out;
   }
 
 
 
 
 
 
 
 
 
 
 
   
   private static Method findTextureSetterLike(Class<?> self, Method[] m) {
     List<Method> list = (List<Method>)Arrays.<Method>stream(m).filter(mm -> Modifier.isPublic(mm.getModifiers())).filter(mm -> { Class<?>[] p = mm.getParameterTypes(); return (p.length == 2 && p[0] == int.class && p[1] == int.class && (mm.getReturnType() == void.class || mm.getReturnType() == self)); }).collect(Collectors.toList());
     if (list.isEmpty()) return null;
     
     Optional<Method> selfRet = list.stream().filter(mm -> (mm.getReturnType() == self)).findFirst();
     return selfRet.orElse(list.get(0));
   }
 
 
 
 
 
 
 
   
   private static Method findTextureSetterLikeSecond(Class<?> self, Method[] m, Method first) {
     List<Method> list = (List<Method>)Arrays.<Method>stream(m).filter(mm -> Modifier.isPublic(mm.getModifiers())).filter(mm -> { if (first != null && mm == first) return false;  Class<?>[] p = mm.getParameterTypes(); return (p.length == 2 && p[0] == int.class && p[1] == int.class && (mm.getReturnType() == void.class || mm.getReturnType() == self)); }).collect(Collectors.toList());
     if (list.isEmpty()) return null; 
     return list.get(0);
   }
 
 
 
   
   private static Field[] safeFields(Class<?> c) {
     
     try { return c.getDeclaredFields(); } catch (Throwable t) { return new Field[0]; }
   
   } private static Method[] safeMethods(Class<?> c) { 
     try { return c.getDeclaredMethods(); } catch (Throwable t) { return new Method[0]; }
      } private static Constructor<?>[] safeCtors(Class<?> c) {
     
     try { return c.getDeclaredConstructors(); } catch (Throwable t) { return (Constructor<?>[])new Constructor[0]; }
   
   }
   private static List<Method> findMethodsBySig(Method[] m, Class<?> ret, Class<?>... params) {
     List<Method> list = new ArrayList<>();
     for (Method mm : m) {
       if (mm.getReturnType() == ret && 
         Arrays.equals((Object[])mm.getParameterTypes(), (Object[])params)) list.add(mm); 
     } 
     return list;
   }
   
   private static Method findFirstBySig(Method[] m, Class<?> ret, Class<?>... params) {
     for (Method mm : m) {
       if (mm.getReturnType() == ret && Arrays.equals((Object[])mm.getParameterTypes(), (Object[])params)) return mm; 
     } 
     return null;
   }
   
   private static boolean match(Class<?>[] p, Class<?>... sig) {
     return Arrays.equals((Object[])p, (Object[])sig);
   }
   
   private static int countType(Class<?>[] p, Class<?> t) {
     int c = 0; for (Class<?> x : p) { if (x == t) c++;  }  return c;
   }
   
   private static String sigKey(Method m) {
     StringBuilder sb = new StringBuilder();
     sb.append(m.getReturnType().getName()).append('(');
     for (Class<?> p : m.getParameterTypes()) sb.append(p.getName()).append(','); 
     sb.append(')');
     return sb.toString();
   }
   
   private static void log(String s) { System.out.println(s); }
   private static void logField(String k, Field f) { log("    [F] " + k + " = " + ((f == null) ? "null" : (f.getName() + " : " + f.getType().getSimpleName()))); } private static void logMethod(String k, Method m) {
     log("    [M] " + k + " = " + ((m == null) ? "null" : (m.getName() + sigKey(m))));
   }
   private static void dumpSummary(Class<?> c) {
     Field[] f = safeFields(c);
     Method[] m = safeMethods(c);
     Constructor[] arrayOfConstructor = (Constructor[])safeCtors(c);
     
     long pubM = Arrays.<Method>stream(m).filter(x -> Modifier.isPublic(x.getModifiers())).count();
     long priM = Arrays.<Method>stream(m).filter(x -> Modifier.isPrivate(x.getModifiers())).count();
     
     int floats = 0, bools = 0, ints = 0, strings = 0, objects = 0, finals = 0;
     for (Field x : f) {
       if (x.getType() == float.class) { floats++; }
       else if (x.getType() == boolean.class) { bools++; }
       else if (x.getType() == int.class) { ints++; }
       else if (x.getType() == String.class) { strings++; }
       else { objects++; }
        if (Modifier.isFinal(x.getModifiers())) finals++;
     
     } 
     log("---- ModelRenderer Summary ----");
     log("Class: " + c.getName());
     log("Fields: " + f.length + " (float=" + floats + ", bool=" + bools + ", int=" + ints + ", str=" + strings + ", obj=" + objects + ", finalCount=" + finals + ")");
     log("Methods: " + m.length + " (public=" + pubM + ", private=" + priM + ")");
     log("Ctors: " + arrayOfConstructor.length);
     log("--------------------------------");
   }
 
   
   public static Method findDoubleGetter(Class<?> clazz) {
     try {
       for (Method m : clazz.getDeclaredMethods()) {
         if (m.getParameterCount() == 0 && m.getReturnType() == double.class) {
           m.setAccessible(true);
           return m;
         } 
       } 
     } catch (Exception e) {
       log("[findDoubleGetter] Hata: " + e.getMessage());
     } 
     return null;
   }
   
   private static Field getListFieldOfType(Class<?> clazz, Class<?> type) {
     for (Field f : clazz.getDeclaredFields()) {
       if (List.class.isAssignableFrom(f.getType())) {
         Type genType = f.getGenericType();
         if (genType instanceof ParameterizedType) {
           ParameterizedType pt = (ParameterizedType)genType;
           Type[] args = pt.getActualTypeArguments();
           if (args.length == 1 && args[0] instanceof Class && 
             args[0] == type) {
             f.setAccessible(true);
             return f;
           } 
         } 
       } 
     } 
     
     return null;
   }
   
   public static Method findGetStackInSlotMethod(byte[] classBytes, Class<?> clazz) {
     try {
       String itemStackInternalName = ItemStackbaba.getName().replace('.', '/');
       
       ClassReader reader = new ClassReader(classBytes);
       ClassNode classNode = new ClassNode();
       reader.accept((ClassVisitor)classNode, 0);
       
       for (MethodNode method : classNode.methods)
       {
         if (!method.desc.equals("(I)L" + itemStackInternalName + ";") || (
           method.access & 0x1) == 0)
           continue; 
         boolean hasArrayLoad = false;
         boolean hasArrayStore = false;
         boolean hasIndexCheck = false;
         boolean returnsArrayElement = false;
         
         for (AbstractInsnNode insn : method.instructions.toArray()) {
           int opcode = insn.getOpcode();
           if (opcode == 50) hasArrayLoad = true; 
           if (opcode == 83) hasArrayStore = true; 
           if (opcode == 161 || opcode == 162 || opcode == 163 || opcode == 164)
             hasIndexCheck = true; 
           if (opcode == 176) returnsArrayElement = true;
         
         } 
         if (hasArrayLoad && !hasArrayStore && hasIndexCheck && returnsArrayElement) {
           try {
             Method reflMethod = clazz.getDeclaredMethod(method.name, new Class[] { int.class });
             if (!Modifier.isPublic(reflMethod.getModifiers()))
               continue;  reflMethod.setAccessible(true);
             return reflMethod;
           } catch (NoSuchMethodException noSuchMethodException) {}
         }
       }
     
     } catch (Throwable t) {
       log("[-] findGetStackInSlotMethod error: " + t.getMessage());
     } 
     
     return null;
   }
 
 
   
   public static double getFieldValue(Field field, Object obj, String name) {
     try {
       field.setAccessible(true);
       return field.getDouble(obj);
     } catch (Exception e) {
       log("Error getting " + name + ": " + e.getMessage());
       return 0.0D;
     } 
   }
   
   public static void mapItemArmor() {
     if (ItemArmor != null)
       return; 
     for (Class<?> clazz : (Iterable<Class<?>>)ClassUtils.getClasses()) {
       
       try {
         Class<?>[] inner = clazz.getDeclaredClasses();
         boolean hasArmorMaterial = false;
         for (Class<?> in : inner) {
           if (in.isEnum() && in.getSimpleName().toLowerCase().contains("material")) {
             hasArmorMaterial = true;
             break;
           } 
         } 
         if (!hasArmorMaterial) {
           continue;
         }
         boolean hasIntField = false, hasEquipField = false;
         for (Field f : clazz.getDeclaredFields()) {
           if (f.getType() == int.class) hasIntField = true; 
           if (f.getType().getName().contains("EntityEquipmentSlot")) hasEquipField = true; 
         } 
         if (!hasIntField || !hasEquipField) {
           continue;
         }
         Method test = Reflector.findMethod(clazz, 1, int.class, new Class[0]);
         if (test == null) {
           continue;
         }
         boolean hasHasColor = false;
         for (Method m : clazz.getDeclaredMethods()) {
           if (m.getReturnType() == boolean.class && (m
             .getParameterTypes()).length == 1 && m
             .getParameterTypes()[0].getName().contains("ItemStack")) {
             hasHasColor = true;
             break;
           } 
         } 
         if (!hasHasColor) {
           continue;
         }
         ItemArmor = clazz;
         log("[+] ItemArmor mapped -> " + clazz.getName());
         return;
       } catch (Throwable throwable) {}
     } 
     
     log("[-] ItemArmor not found!");
   }
 
   
   public static double getFieldValue2(Object obj, String name) {
     if (obj == null || name == null) return 0.0D; 
     try {
       Class<?> clazz = obj.getClass();
       Field field = null;
 
       
       while (clazz != null) {
         try {
           field = clazz.getDeclaredField(name);
           break;
         } catch (NoSuchFieldException e) {
           clazz = clazz.getSuperclass();
         } 
       } 
       
       if (field == null) {
         log("[-] Field not found: " + name);
         return 0.0D;
       } 
       
       field.setAccessible(true);
       return field.getDouble(obj);
     } catch (Exception e) {
       log("Error getting " + name + ": " + e.getMessage());
       return 0.0D;
     } 
   }
   
   public static void log(Object msg) {
     try (OutputStreamWriter writer = new OutputStreamWriter(new FileOutputStream("C:\\RenaProducts\\javalog.txt", true), StandardCharsets.UTF_8)) {
       LocalDateTime now = LocalDateTime.now();
       writer.write(msg + "\n");
     } catch (IOException e) {
       System.err.println("Log write error: " + e.getMessage());
     } 
   } }


