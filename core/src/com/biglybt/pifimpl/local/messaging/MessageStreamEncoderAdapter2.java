/*
 * Copyright (C) Bigly Software, Inc, All Rights Reserved.
 *
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation; either version 2 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA 02111-1307  USA
 */

package com.biglybt.pifimpl.local.messaging;

import com.biglybt.pif.messaging.Message;
import com.biglybt.pif.messaging.MessageStreamEncoder;
import com.biglybt.pif.network.RawMessage;
import com.biglybt.pifimpl.local.network.RawMessageAdapter;

public class 
MessageStreamEncoderAdapter2
	implements MessageStreamEncoder
{
	private final com.biglybt.core.peermanager.messaging.MessageStreamEncoder	core_encoder;
	
	public 
	MessageStreamEncoderAdapter2(
		com.biglybt.core.peermanager.messaging.MessageStreamEncoder	_core_encoder )
	{
		core_encoder = _core_encoder;
	}
	
	public RawMessage 
	encodeMessage( 
		Message message )
	{
		if ( message instanceof MessageAdapter ){
			com.biglybt.core.peermanager.messaging.Message core_message = ((MessageAdapter)message).getCoreMessage();
			
			com.biglybt.core.networkmanager.RawMessage[] messages = core_encoder.encodeMessage( core_message );
			
			if ( messages.length != 1 ){
				
				throw(new RuntimeException( "unsupported" ));
			}
			
			return( new RawMessageAdapter( messages[0] ));
			
		}else{
			
			throw(new RuntimeException( "unsupported" ));
		}
	}
	
	public Message[]
	getSupportedMessages()
	{
		com.biglybt.core.peermanager.messaging.Message[] messages = core_encoder.getSupportedMessages();
		
		if ( messages == null ){
			
			return( new Message[0]);
			
		}else{
		
			Message[] result = new Message[messages.length];
			
			for ( int i=0; i<messages.length; i++ ){
			
				result[i] = new MessageAdapter( messages[i] );
			}
			
			return( result );
		}
	}
}
