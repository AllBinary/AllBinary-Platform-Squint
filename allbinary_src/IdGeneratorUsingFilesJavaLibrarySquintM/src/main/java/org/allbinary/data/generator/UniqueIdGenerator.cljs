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
  (JR/fdefault this :newFile nil)
  (JR/fdefault this :id 0)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :id 0)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UniqueIdGenerator)] (jinit_0 o) o))

    
(defn jm_initialize_1 [this p_value]
  (let [ l_value p_value l_idData (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :newFile) :jm_createNewFile_0)
            (vreset! l_idData (JR/invoke (JR/scall 'DataOutputStreamFactory :jm_getInstance_0) :jm_getInstanceForAbFile_1 (JR/fget this :newFile)))
            (JR/invoke @l_idData :jm_writeLong_1 l_value))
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
            (JR/fset this :newFile (JR/scall 'AbFile :jm_createAbFile_1 l_filePathName)))))
(JR/signature 'UniqueIdGenerator :jm_setFile_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_setFile_2)

    
(defn jm_getNext_0 [this]
  (let [ l_idData (volatile! nil) l_idOutData (volatile! nil) l_idFile (volatile! nil) l_idOutFile (volatile! nil) l_idLong (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_idData nil)
            (vreset! l_idOutData nil)
            (try (do
                (vreset! l_idFile (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 (JR/fget this :newFile)))
                (vreset! l_idData (AbDataInputStream/jnew_1 @l_idFile))
                (JR/fset this :id (JR/invoke @l_idData :jm_readLong_0))
                (vreset! l_idOutFile (JR/scall 'AbFileOutputStream :jm_createFromAbFile_1 (JR/fget this :newFile)))
                (vreset! l_idOutData (AbDataOutputStream/jnew_1 @l_idOutFile))
                (JR/invoke @l_idOutData :jm_writeLong_1 (JR/unchecked-add (JR/fget this :id) 1))
                (vreset! l_idLong (long (JR/fget this :id)))
                (JR/jreturn (JR/to-string-of @l_idLong)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :IDLOGGING))
                    (do
                    (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this "getNext" @l_e)))
                (JR/jreturn "Error")) :else (throw jt))))
                (finally
                (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_idData)
                (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_idOutData)))))))



