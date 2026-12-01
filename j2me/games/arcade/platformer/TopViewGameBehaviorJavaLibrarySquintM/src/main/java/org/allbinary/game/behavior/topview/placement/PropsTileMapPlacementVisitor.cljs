;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.game.behavior.topview.placement

(ns PropsTileMapPlacementVisitor (:require-macros [JR]))

(JR/register 'PropsTileMapPlacementVisitor 'TileMapPlacementVisitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :randomFactory nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :randomFactory (JR/scall 'MyRandomFactory :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  (TileMapPlacementVisitor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'PropsTileMapPlacementVisitor)] (jinit_0 o) o))

    
(defn jm_visit_2 [this p_lastMap p_mapData]
  (let [ l_lastMap (volatile! p_lastMap) l_mapData (volatile! p_mapData) l_layerIndex (volatile! nil) l_tileLayer (volatile! nil) l_mapArray (volatile! nil) l_size (volatile! nil) l_size2 (volatile! nil) l_randomInt (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_layerIndex 0)
        (vreset! l_tileLayer (JR/invoke @l_lastMap :jm_getLayer_1 @l_layerIndex))
        (vreset! l_mapArray (JR/invoke @l_tileLayer :jm_getMapArray_0))
        (vreset! l_size (JR/alen @l_mapData))
        (vreset! l_size2 (JR/alen (JR/aget* @l_mapData 0)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 @l_size2) (do (JR/vinc l_index2 1 :int false))
                (if (JR/eq (JR/aget* (JR/aget* @l_mapArray @l_index) @l_index2) 14)
                    (do
                    nil)
                    (do
                    (JR/invoke this :jm_visit2_4 @l_mapArray @l_mapData @l_index @l_index2)))
                (if (== (rem @l_index 7) 0)
                    (do
                    (if (JR/eq (JR/aget* (JR/aget* @l_mapArray @l_index) @l_index2) 19)
                        (do
                        (vreset! l_randomInt (JR/invoke (JR/fget this :randomFactory) :jm_getAbsoluteNextIntAllowZero_1 3))
                        (if (== @l_randomInt 0)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 1))
                            (if (== @l_randomInt 1)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 81))
                            (if (== @l_randomInt 2)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 97))))))
                        (if (JR/eq (JR/aget* (JR/aget* @l_mapArray @l_index) @l_index2) 17)
                        (do
                        (vreset! l_randomInt (JR/invoke (JR/fget this :randomFactory) :jm_getAbsoluteNextIntAllowZero_1 3))
                        (if (== @l_randomInt 0)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 17))
                            (if (== @l_randomInt 1)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 81))
                            (if (== @l_randomInt 2)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 97))))))))))
                (if (== (rem @l_index2 7) 0)
                    (do
                    (if (JR/eq (JR/aget* (JR/aget* @l_mapArray @l_index) @l_index2) 34)
                        (do
                        (vreset! l_randomInt (JR/invoke (JR/fget this :randomFactory) :jm_getAbsoluteNextIntAllowZero_1 4))
                        (if (== @l_randomInt 0)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 33))
                            (if (== @l_randomInt 1)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 65))
                            (if (== @l_randomInt 2)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 81))
                            (if (== @l_randomInt 3)
                            (do
                            (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 97))))))))))))))))
(JR/signature 'PropsTileMapPlacementVisitor :jm_visit_2 "Lorg/mapeditor/core/TiledMap;[[I" 'jm_visit_2)

    
(defn jm_visit2_4 [this p_mapArray p_mapData p_index p_index2]
  (let [ l_mapArray (volatile! p_mapArray) l_mapData (volatile! p_mapData) l_index (volatile! p_index) l_index2 (volatile! p_index2) l_commonStrings (volatile! nil) l_countX (volatile! nil) l_countY (volatile! nil) l_index3 (volatile! nil) l_index6 (volatile! nil) l_index5 (volatile! nil) l_x (volatile! nil) l_y (volatile! nil) l_index4 (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_countX 0)
        (vreset! l_countY 0)
        (vreset! l_index3 (int (JR/unchecked-subtract @l_index 1)))
        (do (vreset! l_index4 (int (JR/unchecked-subtract @l_index2 1)))
            (JR/jfor false false (> @l_index4 0) (do (JR/vinc l_index4 -1 :int false))
            (JR/vinc l_index3 -1 :int false)
            (if (or (< @l_index3 0) (< @l_index4 0))
                (do
                (JR/jreturn)))
            (if (or (not (JR/eq (JR/aget* (JR/aget* @l_mapArray @l_index3) @l_index4) 14)) (not (JR/eq (JR/aget* (JR/aget* @l_mapData @l_index3) @l_index4) 0)))
                (do
                (if (and (> @l_countX 10) (> @l_countY 10))
                    (do
                    (do (vreset! l_index5 (int (JR/unchecked-add @l_index3 1)))
                        (JR/jfor false false (< @l_index5 (int (JR/unchecked-subtract @l_index 1))) (do (JR/vinc l_index5 1 :int false))
                        (do (vreset! l_index6 (int (JR/unchecked-add @l_index4 1)))
                            (JR/jfor false false (< @l_index6 (int (JR/unchecked-subtract @l_index2 1))) (do (JR/vinc l_index6 1 :int false))
                            (if (or (not (JR/eq (JR/aget* (JR/aget* @l_mapArray @l_index5) @l_index6) 14)) (not (JR/eq (JR/aget* (JR/aget* @l_mapData @l_index5) @l_index6) 0)))
                                (do
                                (JR/jreturn)))))))
                    (vreset! l_x (int (JR/unchecked-subtract @l_index (JR/idiv @l_countX 2))))
                    (vreset! l_y (int (JR/unchecked-subtract @l_index2 (JR/idiv @l_countY 2))))
                    (if (and (and (and (>= @l_x 0) (>= @l_y 0)) (< @l_x (JR/alen @l_mapData))) (< @l_y (JR/alen (JR/aget* @l_mapData 0))))
                        (do
                        nil))))
                (JR/jreturn)))
            (JR/vinc l_countY 1 :int false)
            (JR/vinc l_countX 1 :int false))))))
(JR/signature 'PropsTileMapPlacementVisitor :jm_visit2_4 "[[I[[III" 'jm_visit2_4)



