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
;; package org.allbinary.media.graphics.geography.map.racetrack

(ns RaceTracksPathPrinter (:require-macros [JR]))

(JR/register 'RaceTracksPathPrinter nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RaceTracksPathPrinter)] (jinit_0 o) o))

    
(defn jm_printPath_1 [this p_list]
  (let [ l_list (volatile! p_list) l_size (volatile! nil) l_anyType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_anyType (JR/invoke @l_list :jm_get_1 @l_index))
            (JR/scall 'PreLogUtil :jm_put_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "pathList.add(cellPositionFactory.getInstance") :jm_append_1 (JR/to-string-of @l_anyType)) :jm_append_1 ");")) this "printPath")))))
(JR/signature 'RaceTracksPathPrinter :jm_printPath_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_printPath_1)

    
(defn jm_printPaths_1 [this p_list]
  (let [ l_list (volatile! p_list) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/println* (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 " Path ") :jm_appendint_1 @l_index) :jm_append_1 (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :COLON_SEP))))
            (JR/invoke this :jm_printPath_1 (JR/invoke @l_list :jm_get_1 @l_index))))))
(JR/signature 'RaceTracksPathPrinter :jm_printPaths_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_printPaths_1)



