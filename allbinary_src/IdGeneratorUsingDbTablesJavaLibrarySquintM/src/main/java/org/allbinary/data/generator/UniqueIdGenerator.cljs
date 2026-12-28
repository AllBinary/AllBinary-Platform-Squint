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
;; package org.allbinary.data.generator

(ns UniqueIdGenerator (:require-macros [JR]))

(JR/register 'UniqueIdGenerator nil '[IdGeneratorInterface])

(def jsv_EXT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_EXT [] (JR/ensure-init jclinit-state jclinit) @jsv_EXT)
(defn jstatic_set_EXT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_EXT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_EXT ".unq")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :idGeneratorEntity nil)
  (JR/fdefault this :name nil)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :idGeneratorEntity (JR/scall 'IdGeneratorEntityFactory :jm_getInstance_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UniqueIdGenerator)] (jinit_0 o) o))

    
(defn jm_initialize_1 [this p_value]
  (let [ l_value p_value l_vector (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_vector (BasicArrayListD/jnew_0))
            (JR/invoke @l_vector :jm_add_1 (JR/fget this :name))
            (JR/invoke @l_vector :jm_add_1 (JR/to-string-of (JR/s l_value)))
            (JR/invoke (JR/fget this :idGeneratorEntity) :jm_insert_1 @l_vector))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :IDLOGGING))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "initialize" @l_e)))) :else (throw jt)))))))
(JR/signature 'UniqueIdGenerator :jm_initialize_1 "I" 'jm_initialize_1)

    
(defn jm_setFile_2 [this p_filePathName p_name]
  (let [ l_filePathName p_filePathName l_name p_name]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :name l_name))))
(JR/signature 'UniqueIdGenerator :jm_setFile_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_setFile_2)

    
(defn jm_getNext_0 [this]
  (let [ l_idLong (volatile! nil) l_newValue (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_idLong (JR/invoke (JR/fget this :idGeneratorEntity) :jm_get_1 (JR/fget this :name)))
                (vreset! l_newValue (JR/s (JR/unchecked-add (JR/invoke @l_idLong :jm_longValue_0) 1)))
                (JR/invoke (JR/fget this :idGeneratorEntity) :jm_update_2 (JR/fget this :name) @l_newValue)
                (JR/jreturn (JR/to-string-of @l_idLong)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :IDLOGGING))
                    (do
                    (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "getNext" @l_e)))
                (JR/jreturn "Error")) :else (throw jt)))))))))



