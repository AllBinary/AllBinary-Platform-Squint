;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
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
;; package org.allbinary.game.layer.geographic.map

(ns ImageMiniMapLayer (:require-macros [JR]))

(JR/register 'ImageMiniMapLayer 'MiniMapLayer '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :image nil)
  (JR/fdefault this :anchor 0)
    (JR/fset this :image (JR/sget 'NullImage "NULL_IMAGE"))
    (JR/fset this :anchor (JR/sget 'Anchor "TOP_LEFT"))
  this)

    
(defn jinit_2 [this p_geographicMapInterface p_viewPosition]
  (let [ l_geographicMapInterface (volatile! p_geographicMapInterface) l_viewPosition (volatile! p_viewPosition)]
        (MiniMapLayer/jinit_2 this @l_geographicMapInterface @l_viewPosition) (jinitfields this))
  this)

(defn jnew_2 [p_geographicMapInterface p_viewPosition ]
  (let [o (JR/alloc 'ImageMiniMapLayer)] (jinit_2 o p_geographicMapInterface p_viewPosition) o))

    
(defn jm_init_0 [this]
  (let [ l_aWidth (volatile! nil) l_aHeight (volatile! nil)]
        (vreset! l_aWidth (JR/invoke (JR/fget this :allBinaryTiledLayer) :jm_getWidth_0))
        (vreset! l_aHeight (JR/invoke (JR/fget this :allBinaryTiledLayer) :jm_getHeight_0))
        (JR/fset this :image (JR/scall 'PaintableToImageUtil :jm_getImage_3 (JR/fget this :allBinaryTiledLayer) @l_aWidth @l_aHeight))))

    
(defn jm_paint_1 [this p_graphics]
  (let [ l_graphics (volatile! p_graphics)]
        (JR/invoke @l_graphics :jm_drawImage_4 (JR/fget this :image) (JR/fget this :x) (JR/fget this :y) (JR/fget this :anchor))
        (JR/invoke this :jm_paintDots_1 @l_graphics)))
(JR/signature 'ImageMiniMapLayer :jm_paint_1 "Ljavax/microedition/lcdui/Graphics;" 'jm_paint_1)



