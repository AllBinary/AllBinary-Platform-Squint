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
;; package org.allbinary.logic.system.loader

(ns NativeLibraryHelperWrapper (:require-macros [JR]))

(JR/register 'NativeLibraryHelperWrapper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :libraryName nil)
  (JR/fdefault this :loader nil)
  (JR/fdefault this :anyType nil)
  this)

    
(defn jinit_1 [this p_libraryName]
  (let [ l_libraryName (volatile! p_libraryName)]
    nil (jinitfields this)
        (JR/invoke this :jm_setLibraryName_1 @l_libraryName))
  this)

(defn jnew_1 [p_libraryName ]
  (let [o (JR/alloc 'NativeLibraryHelperWrapper)] (jinit_1 o p_libraryName) o))

    
(defn jm_load_0 [this]
  (let [ l_params (volatile! nil) l_classes (volatile! nil) l_myClass (volatile! nil) l_constructor (volatile! nil) l_commonStrings (volatile! nil) l_method (volatile! nil)]
        (vreset! l_params (JR/anew "Object" 1 1))
        (JR/aset* @l_params 0 (JR/invoke this :jm_getLibraryName_0))
        (vreset! l_classes (JR/anew "Object" 1 1))
        (JR/aset* @l_classes 0 (JR/class-name (JR/invoke this :jm_getLibraryName_0)))
        (JR/fset this :loader (NativeLibraryClassLoader/jnew_1 (JR/invoke (JR/class-name this) :jm_getClassLoader_0)))
        (vreset! l_myClass (JR/invoke (JR/fget this :loader) :jm_loadClass_1 "dynamic.NativeLibraryHelper"))
        (vreset! l_constructor (JR/invoke @l_myClass :jm_getConstructor_1 @l_classes))
        (JR/fset this :anyType (JR/invoke @l_constructor :jm_newInstance_1 @l_params))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_method (JR/invoke (JR/class-name (JR/fget this :anyType)) :jm_getMethod_2 (JR/fget @l_commonStrings :LOAD) nil))
        (JR/invoke @l_method :jm_invoke_2 (JR/fget this :anyType) nil)))

    
(defn jm_unload_0 [this]
  (let []
        (JR/fset this :anyType nil)
        (JR/fset this :loader nil)
        (java.lang.System/gc)
        (java.lang.System/gc)))

    
(defn jm_toString_0 [this]
  (let []
        (str (JR/s "Library: ") (JR/s (JR/invoke this :jm_getLibraryName_0)))))

    
(defn jm_getLibraryName_0 [this]
  (let []
        (JR/fget this :libraryName)))

    
(defn jm_setLibraryName_1 [this p_libraryName]
  (let [ l_libraryName (volatile! p_libraryName)]
        (JR/fset this :libraryName @l_libraryName)))
(JR/signature 'NativeLibraryHelperWrapper :jm_setLibraryName_1 "Ljava/lang/String;" 'jm_setLibraryName_1)



