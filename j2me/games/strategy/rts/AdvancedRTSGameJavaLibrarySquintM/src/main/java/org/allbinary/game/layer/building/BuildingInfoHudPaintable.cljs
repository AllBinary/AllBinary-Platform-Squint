;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2006 AllBinary 
;;  
;; By agreeing to this license you and any business entity you represent are 
;; legally bound to the AllBinary Open License Version 1 legal agreement. 
;;  
;; You may obtain the AllBinary Open License Version 1 legal agreement from 
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository. 
;;  
;; Created By: Travis Berthelot 
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.game.layer.building

(ns BuildingInfoHudPaintable (:require-macros [JR]))

(JR/register 'BuildingInfoHudPaintable 'SelectionHudPaintable '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (BuildingInfoHudPaintable/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :HEALTH nil)
  (JR/fdefault this :productivityHud nil)
  (JR/fdefault this :efficiencyHud nil)
  (JR/fdefault this :healthHud nil)
  (JR/fdefault this :maxHealthHud nil)
  (JR/fdefault this :rtsLayer nil)
  (JR/fdefault this :currentHealth 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :HEALTH "Health:")
    (JR/fset this :rtsLayer (JR/sget 'NullPathFindingLayer "NULL_PATH_FINDING_LAYER"))
    (JR/fset this :currentHealth 0)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (BuildingInfoHudPaintable/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_numberStringHudFactory (volatile! nil) l_productivityHud (volatile! nil) l_efficiencyHud (volatile! nil) l_healthHud (volatile! nil) l_maxHealthHud (volatile! nil) l_basicHudFactory (volatile! nil) l_basicColor (volatile! nil) l_textX (volatile! nil) l_y (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
    (SelectionHudPaintable/jinit_0 this) (jinitfields this)
        (vreset! l_numberStringHudFactory (JR/scall 'NumberStringHudFactory :jm_getInstance_0))
        (vreset! l_productivityHud (JR/fget @l_numberStringHudFactory :NULL_NUMBER_STRING_HUD))
        (vreset! l_efficiencyHud (JR/fget @l_numberStringHudFactory :NULL_NUMBER_STRING_HUD))
        (vreset! l_healthHud (JR/fget @l_numberStringHudFactory :NULL_NUMBER_STRING_HUD))
        (vreset! l_maxHealthHud (JR/fget @l_numberStringHudFactory :NULL_NUMBER_STRING_HUD))
        (try (do
            (vreset! l_basicHudFactory (JR/scall 'BasicHudFactory :jm_getInstance_0))
            (vreset! l_basicColor (JR/invoke this :jm_getBasicColorP_0))
            (vreset! l_textX (JR/fget this :textX))
            (vreset! l_y (JR/fget this :y))
            (vreset! l_productivityHud (BuildingInfoHudPaintable_BuildingNumberHud/jnew_9 "Productivity:" 999 @l_basicHudFactory @l_basicColor @l_textX @l_y 1 0 true))
            (vreset! l_efficiencyHud (BuildingInfoHudPaintable_BuildingNumberHud/jnew_9 "Efficiency:" 999 @l_basicHudFactory @l_basicColor @l_textX @l_y 2 0 false))
            (vreset! l_healthHud (BuildingInfoHudPaintable_BuildingNumberHud/jnew_9 (JR/fget this :HEALTH) 99999 @l_basicHudFactory @l_basicColor @l_textX @l_y 3 0 true))
            (vreset! l_maxHealthHud (BuildingInfoHudPaintable_BuildingNumberHud/jnew_9 "/ " 99999 @l_basicHudFactory @l_basicColor @l_textX @l_y 3 (int (JR/unchecked-add (JR/slength (JR/fget this :HEALTH)) 1)) false)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :CONSTRUCTOR) @l_e)) :else (throw jt)))))
        (JR/fset this :productivityHud @l_productivityHud)
        (JR/fset this :efficiencyHud @l_efficiencyHud)
        (JR/fset this :healthHud @l_healthHud)
        (JR/fset this :maxHealthHud @l_maxHealthHud))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BuildingInfoHudPaintable)] (jinit_0 o) o))

    
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil) l_totalLength (volatile! nil)]
        (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
        (vreset! l_totalLength (int (JR/unchecked-add (JR/slength (JR/fget this :HEALTH)) (JR/invoke (JR/scall 'MathUtil :jm_getInstance_0) :jm_getTotalDigits_1 (JR/fget this :currentHealth)))))
        (JR/invoke (JR/fget this :maxHealthHud) :jm_setX_1 (JR/add (JR/fget this :textX) (JR/scall 'MyFontProcessor :jm_defaultStringWidth_2 @l_font @l_totalLength)))
        (JR/fset this :myFontProcessor (JR/scall 'MyFontProcessor :jm_getInstance_0))))
(JR/signature 'BuildingInfoHudPaintable :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)

    
(defn jm_setBasicColorP_1 [this p_basicColor]
  (let [ l_basicColor (volatile! p_basicColor)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_setBasicColorP_1 @l_basicColor)
        (JR/invoke (JR/fget this :productivityHud) :jm_setBasicColorP_1 @l_basicColor)
        (JR/invoke (JR/fget this :efficiencyHud) :jm_setBasicColorP_1 @l_basicColor)
        (JR/invoke (JR/fget this :healthHud) :jm_setBasicColorP_1 @l_basicColor)
        (JR/invoke (JR/fget this :maxHealthHud) :jm_setBasicColorP_1 @l_basicColor)))
(JR/signature 'BuildingInfoHudPaintable :jm_setBasicColorP_1 "Lorg/allbinary/graphics/color/BasicColor;" 'jm_setBasicColorP_1)

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke-super 'SelectionHudPaintable this :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :myFontProcessor) :jm_process_1 @l_graphics)
        (JR/invoke (JR/fget this :productivityHud) :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :efficiencyHud) :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :healthHud) :jm_paint_1 @l_graphics)
        (JR/invoke (JR/fget this :maxHealthHud) :jm_paint_1 @l_graphics)
        (JR/invoke (JR/invoke this :jm_getAnimationInterface_0) :jm_paintXY_3 @l_graphics (JR/fget this :imageX) (JR/fget this :y))))
(JR/signature 'BuildingInfoHudPaintable :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)

    
(defn jm_updateSelectionInfo_0 [this]
  (let [ l_buildingLayer (volatile! nil)]
        (vreset! l_buildingLayer (JR/fget this :rtsLayer))
        (JR/invoke this :jm_setName_1 (JR/invoke @l_buildingLayer :jm_getName_0))
        (JR/invoke this :jm_setAnimationInterface_1 (JR/invoke @l_buildingLayer :jm_getVerticleBuildAnimationInterface_0))
        (JR/invoke (JR/fget this :productivityHud) :jm_set_1 (JR/invoke @l_buildingLayer :jm_getProductivity_0))
        (JR/invoke (JR/fget this :efficiencyHud) :jm_set_1 (JR/idiv (JR/invoke @l_buildingLayer :jm_getEfficiency_0) 100))
        (JR/fset this :currentHealth (JR/invoke (JR/invoke @l_buildingLayer :jm_getHealthInterface_0) :jm_getHealth_0))
        (JR/invoke (JR/fget this :healthHud) :jm_set_1 (JR/fget this :currentHealth))
        (JR/fset this :myFontProcessor (JR/fget this :updateMyFontProcessor))
        (JR/invoke (JR/fget this :maxHealthHud) :jm_set_1 (JR/invoke (JR/invoke @l_buildingLayer :jm_getHealthInterface_0) :jm_getMaxHealth_0))))

    
(defn jm_setRtsLayer_1 [this p_rtsLayer]
  (let [ l_rtsLayer (volatile! p_rtsLayer)]
        (JR/fset this :rtsLayer @l_rtsLayer)))
(JR/signature 'BuildingInfoHudPaintable :jm_setRtsLayer_1 "Lorg/allbinary/game/layer/PathFindingLayerInterface;" 'jm_setRtsLayer_1)


(ns BuildingInfoHudPaintable_BuildingNumberHud (:require-macros [JR]))

(JR/register 'BuildingInfoHudPaintable_BuildingNumberHud 'NumberStringHud '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :baseTextX 0)
  (JR/fdefault this :baseY 0)
  (JR/fdefault this :row 0)
  (JR/fdefault this :prefixLength 0)
  (JR/fdefault this :positionBeforeMeasurement false)
  this)

        
(defn jinit_9 [this p_label p_maximum p_basicHudFactory p_basicColor p_baseTextX p_baseY p_row p_prefixLength p_positionBeforeMeasurement]
  (let [ l_label (volatile! p_label) l_maximum (volatile! p_maximum) l_basicHudFactory (volatile! p_basicHudFactory) l_basicColor (volatile! p_basicColor) l_baseTextX (volatile! p_baseTextX) l_baseY (volatile! p_baseY) l_row (volatile! p_row) l_prefixLength (volatile! p_prefixLength) l_positionBeforeMeasurement (volatile! p_positionBeforeMeasurement)]
            (NumberStringHud/jinit_6 this @l_label @l_maximum (JR/fget @l_basicHudFactory :ABSOLUTE) (JR/fget @l_basicHudFactory :HORIZONTAL) 0 @l_basicColor) (jinitfields this)
            (JR/fset this :baseTextX @l_baseTextX)
            (JR/fset this :baseY @l_baseY)
            (JR/fset this :row @l_row)
            (JR/fset this :prefixLength @l_prefixLength)
            (JR/fset this :positionBeforeMeasurement @l_positionBeforeMeasurement))
  this)

(defn jnew_9 [p_label p_maximum p_basicHudFactory p_basicColor p_baseTextX p_baseY p_row p_prefixLength p_positionBeforeMeasurement ]
  (let [o (JR/alloc 'BuildingInfoHudPaintable_BuildingNumberHud)] (jinit_9 o p_label p_maximum p_basicHudFactory p_basicColor p_baseTextX p_baseY p_row p_prefixLength p_positionBeforeMeasurement) o))

        
(defn jm_updateMeasurement_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics) l_font (volatile! nil)]
            (if (not (JR/fget this :positionBeforeMeasurement))
                (do
                (JR/invoke-super 'NumberStringHud this :jm_updateMeasurement_1 @l_graphics)))
            (vreset! l_font (JR/invoke @l_graphics :jm_getFont_0))
            (JR/fset this :updateMaxWidth (int (JR/unchecked-add (JR/fget this :baseTextX) (JR/imul (JR/fget this :prefixLength) (JR/invoke @l_font :jm_getHeight_0)))))
            (JR/fset this :updateMaxHeight (int (JR/unchecked-add (JR/fget this :baseY) (JR/imul (JR/fget this :row) (JR/invoke @l_font :jm_getHeight_0)))))
            (if (JR/fget this :positionBeforeMeasurement)
                (do
                (JR/invoke-super 'NumberStringHud this :jm_updateMeasurement_1 @l_graphics)))))
(JR/signature 'BuildingInfoHudPaintable_BuildingNumberHud :jm_updateMeasurement_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_updateMeasurement_1)



