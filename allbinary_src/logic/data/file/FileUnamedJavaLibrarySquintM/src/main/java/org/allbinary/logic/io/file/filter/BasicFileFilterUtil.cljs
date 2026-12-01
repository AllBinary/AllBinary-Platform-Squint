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
;; package org.allbinary.logic.io.file.filter

(ns BasicFileFilterUtil (:require-macros [JR]))

(JR/register 'BasicFileFilterUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'BasicFileFilterUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_extension]
  (let [this nil l_extension (volatile! p_extension) l_vector (volatile! nil) l_includeFileExtensionsBooleanFileVisitor (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (JR/invoke @l_vector :jm_add_1 @l_extension)
        (vreset! l_includeFileExtensionsBooleanFileVisitor (IncludeFileExtensionsBooleanFileVisitor/jnew_1 @l_vector))
        (VisitorFileFilter/jnew_1 @l_includeFileExtensionsBooleanFileVisitor)))



