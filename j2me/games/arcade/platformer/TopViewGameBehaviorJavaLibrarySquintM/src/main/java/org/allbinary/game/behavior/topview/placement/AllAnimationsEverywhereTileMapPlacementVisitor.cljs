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

(ns AllAnimationsEverywhereTileMapPlacementVisitor (:require-macros [JR]))

(JR/register 'AllAnimationsEverywhereTileMapPlacementVisitor 'TileMapPlacementVisitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  (TileMapPlacementVisitor/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AllAnimationsEverywhereTileMapPlacementVisitor)] (jinit_0 o) o))

    
(defn jm_visit_2 [this p_lastMap p_mapData]
  (let [ l_lastMap (volatile! p_lastMap) l_mapData (volatile! p_mapData) l_size (volatile! nil) l_size2 (volatile! nil) l_index2 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/alen @l_mapData))
        (vreset! l_size2 (int (JR/unchecked-subtract (JR/alen (JR/aget* @l_mapData 0)) 7)))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (do (vreset! l_index2 0)
                (JR/jfor false false (< @l_index2 @l_size2) (do (vreset! l_index2 (int (JR/unchecked-add @l_index2 7))))
                (JR/aset* (JR/aget* @l_mapData @l_index) @l_index2 1)
                (JR/aset* (JR/aget* @l_mapData @l_index) (int (JR/unchecked-add @l_index2 1)) 17)
                (JR/aset* (JR/aget* @l_mapData @l_index) (int (JR/unchecked-add @l_index2 2)) 33)
                (JR/aset* (JR/aget* @l_mapData @l_index) (int (JR/unchecked-add @l_index2 3)) 49)
                (JR/aset* (JR/aget* @l_mapData @l_index) (int (JR/unchecked-add @l_index2 4)) 65)
                (JR/aset* (JR/aget* @l_mapData @l_index) (int (JR/unchecked-add @l_index2 5)) 81)
                (JR/aset* (JR/aget* @l_mapData @l_index) (int (JR/unchecked-add @l_index2 6)) 97)))))))
(JR/signature 'AllAnimationsEverywhereTileMapPlacementVisitor :jm_visit_2 "Lorg/mapeditor/core/TiledMap;[[I" 'jm_visit_2)



