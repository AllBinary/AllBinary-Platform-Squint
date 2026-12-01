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
;; package org.allbinary.logic.io.file

(ns FileLockUtil (:require-macros [JR]))

(JR/register 'FileLockUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FileLockUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileLockUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FileLockUtil)] (jinit_0 o) o))

    
(defn jm_getAll_2 [this p_vector p_isReturnOnFailure]
  (let [ l_vector (volatile! p_vector) l_isReturnOnFailure (volatile! p_isReturnOnFailure) l_fileLockVector (volatile! nil) l_size (volatile! nil) l_file (volatile! nil) l_fileLock (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_fileLockVector (BasicArrayListD/jnew_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_file (JR/invoke @l_vector :jm_get_1 @l_index))
            (vreset! l_fileLock (JR/invoke this :jm_getLock_1 @l_file))
            (if (some? @l_fileLock)
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "File Lock Obtained: ") (JR/s (JR/invoke @l_file :jm_getAbsolutePath_0))) this "getAll")
                (JR/invoke @l_fileLockVector :jm_add_1 @l_fileLock))
                (if @l_isReturnOnFailure
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Total Locks Obtained: ") (JR/s (JR/invoke @l_fileLockVector :jm_size_0))) this "getAll")
                (JR/jreturn @l_fileLockVector))))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Total Locks Obtained: ") (JR/s (JR/invoke @l_fileLockVector :jm_size_0))) this "getAll")
        @l_fileLockVector)))
(JR/signature 'FileLockUtil :jm_getAll_2 "Lorg/allbinary/util/BasicArrayList;Z" 'jm_getAll_2)

    
(defn jm_getAllPossible_1 [this p_vector]
  (let [ l_vector (volatile! p_vector)]
        (JR/invoke this :jm_getAll_2 @l_vector false)))
(JR/signature 'FileLockUtil :jm_getAllPossible_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_getAllPossible_1)

    
(defn jm_getAllOrNone_1 [this p_vector]
  (let [ l_vector (volatile! p_vector) l_fileLockVector (volatile! nil)]
        (vreset! l_fileLockVector (JR/invoke this :jm_getAll_2 @l_vector true))
        (if (not (== (JR/invoke @l_vector :jm_size_0) (JR/invoke @l_fileLockVector :jm_size_0)))
            (do
            (BasicArrayListD/jnew_0))
            (do
            @l_fileLockVector))))
(JR/signature 'FileLockUtil :jm_getAllOrNone_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_getAllOrNone_1)

    
(defn jm_getLock_1_oLorg_allbinary_logic_io_file_AbFile_ [this p_file]
  (let [ l_file (volatile! p_file) l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (JR/invoke this :jm_getLock_1 (JR/scall 'AbFileOutputStream :jm_createFromAbFileAppend_2 @l_file true))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception returns null" this "getLock" @l_e)
            (JR/jreturn nil)) :else (throw jt))))
            (finally
            nil)))))
(JR/signature 'FileLockUtil :jm_getLock_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_getLock_1_oLorg_allbinary_logic_io_file_AbFile_)

(declare jm_getLock_1_oLorg_allbinary_logic_io_file_AbFile_ jm_getLock_1_oLorg_allbinary_logic_io_AbFileOutputStream_ jm_getLock_1_oLjava_nio_channels_FileChannel_)
(defn jm_getLock_1 [& jargs]
  (JR/overload "jm_getLock_1" [["Lorg/allbinary/logic/io/file/AbFile;" jm_getLock_1_oLorg_allbinary_logic_io_file_AbFile_]["Lorg/allbinary/logic/io/AbFileOutputStream;" jm_getLock_1_oLorg_allbinary_logic_io_AbFileOutputStream_]["Ljava/nio/channels/FileChannel;" jm_getLock_1_oLjava_nio_channels_FileChannel_]] (rest jargs) jargs))

    
(defn jm_getLock_1_oLorg_allbinary_logic_io_AbFileOutputStream_ [this p_fileOutputStream]
  (let [ l_fileOutputStream (volatile! p_fileOutputStream) l_fileLock (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_fileLock (JR/invoke this :jm_getLock_1 (JR/invoke @l_fileOutputStream :jm_getChannel_0)))
            (JR/jreturn @l_fileLock))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception returns null" this "getLock" @l_e)
            (JR/jreturn nil)) :else (throw jt))))
            (finally
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Finally - Closing FileOutputStream" this "getLock")
            (JR/invoke (JR/scall 'StreamUtil :jm_getInstance_0) :jm_close_1 @l_fileOutputStream))))))
(JR/signature 'FileLockUtil :jm_getLock_1 "Lorg/allbinary/logic/io/AbFileOutputStream;" 'jm_getLock_1_oLorg_allbinary_logic_io_AbFileOutputStream_)

    
(defn jm_getLock_1_oLjava_nio_channels_FileChannel_ [this p_fileChannel]
  (let [ l_fileChannel (volatile! p_fileChannel) l_fileLock (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_fileLock (JR/invoke @l_fileChannel :jm_tryLock_0))
            (JR/jreturn @l_fileLock))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception returns null" this "getLock" @l_e)
            (JR/jreturn nil)) :else (throw jt))))
            (finally
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Finally - Closing FileChannel" this "getLock")
            (JR/invoke @l_fileChannel :jm_close_0))))))
(JR/signature 'FileLockUtil :jm_getLock_1 "Ljava/nio/channels/FileChannel;" 'jm_getLock_1_oLjava_nio_channels_FileChannel_)



